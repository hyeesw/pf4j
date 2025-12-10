package com.example.plugin;

import com.example.api.Greeting;
import org.pf4j.Extension;

// 실제로 호스트가 사용하는 "기능" 구현체
@Extension
public class KoreanGreeting implements Greeting {

    @Override
    public String getGreeting() {
        return "koreanGreeting extension!!";
    }
}
