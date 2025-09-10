package com.example.dummy.controller;

import com.example.dummy.model.User;
import com.example.dummy.service.UserService;
import com.example.dummy.validation.SearchQueryValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(SearchQueryValidator.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john.doe@example.com");
        user.setSsn("123-456-7890");
    }

    @Test
    void searchUsers() throws Exception {
        when(userService.searchUsers("John")).thenReturn(Collections.singletonList(user));
        mockMvc.perform(get("/api/users/search?q=John"))
                .andExpect(status().isOk());
    }

    @Test
    void findById() throws Exception {
        when(userService.findById(1L)).thenReturn(user);
        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk());
    }

    @Test
    void findByEmail() throws Exception {
        when(userService.findByEmail("john.doe@example.com")).thenReturn(user);
        mockMvc.perform(get("/api/users/email/john.doe@example.com"))
                .andExpect(status().isOk());
    }
}
