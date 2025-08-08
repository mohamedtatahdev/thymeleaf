package com.hb.cda.thymeleafproject;


import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hb.cda.thymeleafproject.entity.Product;
import com.hb.cda.thymeleafproject.entity.User;
import com.hb.cda.thymeleafproject.repository.ProductRepository;
import com.hb.cda.thymeleafproject.repository.UserRepository;

@Configuration
public class DataFixture {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepo, ProductRepository productRepo, PasswordEncoder encoder) {
        return args -> {
            // Users
            if (userRepo.findAll().isEmpty()) {
                userRepo.saveAll(List.of(
                        new User("user1", encoder.encode("password1"), "ROLE_USER"),
                        new User("admin", encoder.encode("admin1234"), "ROLE_ADMIN")
                ));
            }

            // Products
            if (productRepo.findAll().isEmpty()) {
                productRepo.saveAll(List.of(
                        new Product("Livre", 19.99, "Un livre passionnant", 15),
                        new Product("Casque", 59.99, "Casque bluetooth", 8),
                        new Product("Lampe", 29.99, "Lampe de bureau LED", 22)
                ));
            }
        };
    }
}
