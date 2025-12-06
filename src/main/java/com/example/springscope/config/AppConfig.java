package com.example.springscope.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class AppConfig {


    @Bean
    @Scope("prototype")
    public AtomicInteger creatCounter(){
        return new AtomicInteger();
    }


    @Bean
    @Scope("singleton")
    public AtomicBoolean createCounter(){
        return new AtomicBoolean();
    }


}
