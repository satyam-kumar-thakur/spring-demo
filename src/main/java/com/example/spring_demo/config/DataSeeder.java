package com.example.spring_demo.config;

import com.example.spring_demo.entity.Todo;
import com.example.spring_demo.repository.TodoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(TodoRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Todo(null, "Widget", "Demo widget product", BigDecimal.valueOf(9.99), 100, "tools", "WID-001", true, null, null),
                        new Todo(null, "Gadget", "Demo gadget product", BigDecimal.valueOf(19.95), 50, "gadgets", "GAD-002", true, null, null)
                ));
            }
        };
    }
}
