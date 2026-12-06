package com.souphax;

import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;

import java.util.List;

public class SoupSuffix extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    public final Setting<String> separator = sgGeneral.add(new StringSetting.Builder()
        .name("separator")
        .description("Text placed between your message and the quote.")
        .defaultValue(" | ")
        .build()
    );

    public final Setting<Boolean> skipCommands = sgGeneral.add(new BoolSetting.Builder()
        .name("skip-commands")
        .description("Do not append quotes to slash commands.")
        .defaultValue(true)
        .build()
    );

    public final Setting<List<String>> guiQuotes = sgGeneral.add(new StringListSetting.Builder()
        .name("quotes")
        .description("Quotes added here are used in addition to those in quotes.txt.")
        .defaultValue(List.of())
        .build()
    );

    public SoupSuffix() {
        super(
            Categories.Misc,
            "SoupSuffix",
            "Appends a random quote from config/souphax/quotes.txt (plus any added in this GUI) to your chat messages."
        );
    }
}
