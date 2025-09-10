package com.example.dummy.config;

import com.example.dummy.model.User;
import com.example.dummy.dto.UserResponse;
import com.example.dummy.repository.UserRepository;
import com.example.dummy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    private final RestTemplate restTemplate;
    private final UserService userService;
    private final UserRepository userRepository;

    @Value("${dummyjson.api.url}")
    private String apiUrl;

    @Override
    public void run(String... args) {
        try {
            logger.info("Clearing existing user data...");
            userRepository.deleteAll();
            logger.info("Existing user data cleared.");

            logger.info("Fetching user data from: {}", apiUrl);
            UserResponse response = restTemplate.getForObject(apiUrl, UserResponse.class);
            if (response != null && response.getUsers() != null) {
                List<User> usersToSave = response.getUsers();
                logger.info("Fetched {} users. Saving to the database.", usersToSave.size());
                for (User user : usersToSave) {
                    logger.debug("Saving user: ID={}, Email={}", user.getId(), user.getEmail());
                }
                userService.saveAll(usersToSave);
                logger.info("Successfully saved {} users.", usersToSave.size());
                userService.massReindex();
            } else {
                logger.warn("No users fetched from the API or response was null.");
            }
        } catch (Exception e) {
            logger.error("Failed to initialize data.", e);
        }
    }
}
