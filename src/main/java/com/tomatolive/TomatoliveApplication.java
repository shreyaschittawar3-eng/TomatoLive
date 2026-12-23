package com.tomatolive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@SpringBootApplication
@EnableRabbit
public class TomatoliveApplication {

    public static void main(String[] args) {
        SpringApplication.run(TomatoliveApplication.class, args);
    }
}