package com.example.plugin;

import com.example.api.Greeting;
import org.pf4j.Extension;

@Extension
public class EnglishGreeting implements Greeting {

    @Override
    public String getGreeting() {
        return "english extension!";
    }
}
