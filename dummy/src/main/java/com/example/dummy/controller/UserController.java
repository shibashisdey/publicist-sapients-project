package com.example.dummy.controller;

import com.example.dummy.model.User;
import com.example.dummy.service.UserService;
import com.example.dummy.validation.SearchQueryValidator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User API", description = "API for searching and retrieving user data")
public class UserController {

    private final UserService userService;
    private final SearchQueryValidator searchQueryValidator;

    @GetMapping("/search")
    @Operation(summary = "Search for users", description = "Searches for users by firstName, lastName, and ssn.")
    public ResponseEntity<List<User>> searchUsers(@Parameter(description = "The search query.") @RequestParam String q) {
        searchQueryValidator.validate(q);
        return ResponseEntity.ok(userService.searchUsers(q));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find a user by ID", description = "Finds a specific user by their ID.")
    public ResponseEntity<User> findById(@Parameter(description = "The ID of the user.") @PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Find a user by email", description = "Finds a specific user by their email address.")
    public ResponseEntity<User> findByEmail(@Parameter(description = "The email of the user.") @PathVariable String email) {
        return ResponseEntity.ok(userService.findByEmail(email));
    }
}
