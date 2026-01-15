package com.example.demo;

import com.example.demo.entities.User;
import com.example.demo.repositories.MessageRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(UserRepository userRepository, MessageRepository messageRepository)
    {
        return args -> {
            User u1 = User.builder()
                    .username("Bobby")
                    .password("123456")
                    .firstName("Bob")
                    .dob(new Date())
                    .build();
            userRepository.save(u1);
            User u2 = User.builder()
                    .username("Alis")
                    .password("123456")
                    .firstName("Alice")
                    .dob(new Date())
                    .build();
            userRepository.save(u2);
            User u3 = User.builder()
                    .username("Chacha")
                    .password("123456")
                    .firstName("Charly")
                    .dob(new Date())
                    .build();
            userRepository.save(u3);
        };
    }
}
