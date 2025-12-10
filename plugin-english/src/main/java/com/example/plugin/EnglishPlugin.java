package com.example.plugin;

import org.pf4j.Plugin;
import org.pf4j.PluginWrapper;

public class EnglishPlugin extends Plugin {

    public EnglishPlugin(PluginWrapper wrapper) {
        super(wrapper);
    }

    @Override
    public void start() {
        System.out.println("EnglishPlugin start");
    }

    @Override
    public void stop() {
        System.out.println("EnglishPlugin stop");
    }
}
