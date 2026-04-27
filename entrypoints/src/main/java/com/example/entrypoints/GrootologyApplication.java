package com.example.entrypoints;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example")
public class GrootologyApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrootologyApplication.class, args);
    }
}
