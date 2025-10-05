package org.example.backend_8_1.config;

import org.example.backend_8_1.model.Account;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Random;

@Configuration
public class AppConfig {

    @Bean
    public Random random() {
        return new Random();
    }

    @Bean
    public Account Account(Random random) {
        return new Account(random);
    }


}
