package com.example.plugin;

import org.pf4j.Plugin;
import org.pf4j.PluginWrapper;

// 플러그인 자체의 라이프사이클 담당 클래스
public class KoreanPlugin extends Plugin {

    public KoreanPlugin(PluginWrapper wrapper) {
        super(wrapper);
    }

    @Override
    public void start() {
        System.out.println("KoreanPlugin start");
    }

    @Override
    public void stop() {
        System.out.println("KoreanPlugin stop");
    }
}
