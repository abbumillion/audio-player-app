package com.audio.player;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AudioPlayerApplication {
    public static void main(String[] args) {
        SpringApplication.run(AudioPlayerApplication.class, args);
        System.out.println("✅ Audio Player Backend started on http://localhost:8080");
    }
}