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

    private final List<String> fileQuotes = new ArrayList<>();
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
            fileQuotes.clear();
            lastModified = Files.getLastModifiedTime(FILE).toMillis();
            for (String line : Files.readAllLines(FILE)) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) fileQuotes.add(trimmed);
            }
            System.out.println("[souphax] loaded " + fileQuotes.size() + " file quotes");
        } catch (IOException e) {
            System.out.println("[souphax] failed to load quotes: " + e);
        }
    }

    public List<String> getFileQuotes() {
        return fileQuotes;
    }

    public String next(List<String> guiQuotes) {
        reloadIfChanged();

        List<String> pool = new ArrayList<>(fileQuotes);
        if (guiQuotes != null) {
            for (String q : guiQuotes) {
                String t = q == null ? "" : q.trim();
                if (!t.isEmpty()) pool.add(t);
            }
        }

        if (pool.isEmpty()) return null;
        if (pool.size() == 1) return pool.get(0);

        String choice;
        int attempts = 0;
        do {
            choice = pool.get(random.nextInt(pool.size()));
        } while (choice.equals(lastPicked) && ++attempts < 5);

        lastPicked = choice;
        return choice;
    }

    public String next() {
        return next(null);
    }
}
