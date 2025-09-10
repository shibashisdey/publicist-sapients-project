package com.example.dummy.dto;

import com.example.dummy.model.User;
import lombok.Data;

import java.util.List;

@Data
public class UserResponse {

    private List<User> users;
    private int total;
    private int skip;
    private int limit;
}
