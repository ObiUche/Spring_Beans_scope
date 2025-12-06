package com.example.springscope.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class AppRunner implements CommandLineRunner {

    private final AtomicInteger counter1;
    private final AtomicInteger counter2;
    private final AtomicBoolean counter3;


    public AppRunner(AtomicInteger counter1, AtomicInteger counter2, AtomicBoolean counter3){

        this.counter1 = counter1;
        this.counter2 = counter2;
        this.counter3 = counter3;
    }


    @Override
    public void run(String... args){
        counter1.addAndGet(2);
        counter2.addAndGet(2);
        counter1.addAndGet(5);
        counter3.setPlain(false);

        System.out.println(counter1.get());
        System.out.println(counter2.get());
        System.out.println(counter3.get());
    }
}
