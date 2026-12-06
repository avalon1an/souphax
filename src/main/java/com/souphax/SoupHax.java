package com.souphax;

import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class SoupHax extends MeteorAddon {

    public static QuoteManager QUOTES;

    @Override
    public void onInitialize() {
        System.out.println("souphax loaded!");

        QUOTES = new QuoteManager();

        Modules.get().add(new HighwayNOOBFix());
        Modules.get().add(new HighwayYESOBFix());
        Modules.get().add(new SoupSuffix());
    }

    @Override
    public void onRegisterCategories() {
    }

    @Override
    public String getPackage() {
        return "com.souphax";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("avalon1an", "souphax"); // update if repo renamed
    }

    @Override
    public String getCommit() {
        return "";
    }
}
