package com.example.soccer;

import com.example.soccer.model.Team;
import com.example.soccer.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoadData {
    @Bean
    CommandLineRunner initDatabase(TeamRepository teamRepository) {
        return args -> {
            if (teamRepository.count() == 0) {
                teamRepository.save(new Team("FC Alpha"));
                teamRepository.save(new Team("Beta United"));
                teamRepository.save(new Team("Gamma FC"));
            }
        };
    }
}
