package com.example.soccer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.soccer")
@EntityScan(basePackages = "com.example.soccer.model")
@EnableJpaRepositories(basePackages = "com.example.soccer.repository")
public class SoccerChampionshipApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoccerChampionshipApplication.class, args);
    }
}
