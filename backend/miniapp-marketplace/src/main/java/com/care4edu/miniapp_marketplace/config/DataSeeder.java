package com.care4edu.miniapp_marketplace.config;

import com.care4edu.miniapp_marketplace.entity.App;
import com.care4edu.miniapp_marketplace.repository.AppRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedApps(AppRepository appRepository) {
        return args -> {
            if (appRepository.count() > 0) return;

            App a1 = new App();
            a1.setName("Attendance Tracker");
            a1.setDescription("Track student attendance quickly.");
            a1.setCategory("School Admin");
            a1.setIconUrl("https://via.placeholder.com/64");
            appRepository.save(a1);

            App a2 = new App();
            a2.setName("Quiz Maker");
            a2.setDescription("Create and share quizzes with students.");
            a2.setCategory("Learning");
            a2.setIconUrl("https://via.placeholder.com/64");
            appRepository.save(a2);

            App a3 = new App();
            a3.setName("Parent Notifications");
            a3.setDescription("Send announcements and reminders to parents.");
            a3.setCategory("Communication");
            a3.setIconUrl("https://via.placeholder.com/64");
            appRepository.save(a3);
        };
    }
}
