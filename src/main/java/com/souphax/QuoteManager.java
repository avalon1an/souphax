package com.souphax;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuoteManager {
    private static final Path DIR =
        Path.of(System.getProperty("user.dir"), "config", "souphax");
    private static final Path FILE = DIR.resolve("quotes.txt");

    private final List<String> quotes = new ArrayList<>();
    private final Random random = new Random();

    private long lastModified = -1;
    private String lastPicked = null;

    public QuoteManager() {
        try {
            Files.createDirectories(DIR);
            if (!Files.exists(FILE)) {
                Files.writeString(FILE,
                    "first quote here\n" +
                    "second quote here\n" +
                    "third quote here");
            }
            reload();
        } catch (IOException e) {
            System.out.println("[souphax] failed to init quotes file: " + e);
        }
    }

    public void reloadIfChanged() {
        try {
            long mod = Files.getLastModifiedTime(FILE).toMillis();
            if (mod != lastModified) reload();
        } catch (IOException e) {
            System.out.println("[souphax] failed to stat quotes file: " + e);
        }
    }

    public void reload() {
        try {
            quotes.clear();
            lastModified = Files.getLastModifiedTime(FILE).toMillis();
            for (String line : Files.readAllLines(FILE)) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) quotes.add(trimmed);
            }
            System.out.println("[souphax] loaded " + quotes.size() + " quotes");
        } catch (IOException e) {
            System.out.println("[souphax] failed to load quotes: " + e);
        }
    }

    public List<String> getQuotes() {
        return quotes;
    }

    public String next() {
        reloadIfChanged();
        if (quotes.isEmpty()) return null;
        if (quotes.size() == 1) return quotes.get(0);

        String choice;
        int attempts = 0;
        do {
            choice = quotes.get(random.nextInt(quotes.size()));
        } while (choice.equals(lastPicked) && ++attempts < 5);

        lastPicked = choice;
        return choice;
    }
}
