package com.example.dummy.service;

import com.example.dummy.model.User;
import com.example.dummy.exception.UserNotFoundException;
import com.example.dummy.repository.UserRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.hibernate.search.mapper.orm.Search;
import org.hibernate.search.mapper.orm.massindexing.MassIndexer;
import org.hibernate.search.mapper.orm.session.SearchSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final EntityManager entityManager;

    @Transactional(readOnly = true)
    public List<User> searchUsers(String query) {
        logger.info("Searching for users with query: {}", query);
        SearchSession searchSession = Search.session(entityManager);

        List<User> users = searchSession.search(User.class)
                .where(f -> f.wildcard()
                        .fields("firstName", "lastName", "ssn")
                        .matching("*" + query + "*"))
                .fetchAll().hits();

        logger.info("Found {} users for query: {}", users.size(), query);
        return users;
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        logger.info("Finding user by id: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with ID " + id + " not found"));
    }

    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        logger.info("Finding user by email: {}", email);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email " + email + " not found"));
    }

    @Transactional
    public void saveAll(List<User> users) {
        logger.info("Saving {} users.", users.size());
        userRepository.saveAll(users);
    }

    @Transactional
    public void massReindex() {
        logger.info("Starting Hibernate Search mass re-indexing...");
        SearchSession searchSession = Search.session(entityManager);
        MassIndexer indexer = searchSession.massIndexer(User.class)
                .threadsToLoadObjects(7) // Adjust based on CPU cores
                .batchSizeToLoadObjects(25);
        try {
            indexer.startAndWait();
            logger.info("Hibernate Search mass re-indexing completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Hibernate Search mass re-indexing interrupted.", e);
        }
    }
}
