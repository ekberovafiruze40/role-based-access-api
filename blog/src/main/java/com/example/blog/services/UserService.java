package com.example.blog.services;

import com.example.blog.dtos.auth.RegisterDto;
import com.example.blog.models.Role;
import com.example.blog.models.User;
import com.example.blog.payloads.ApiResponse;

import java.util.Set;

public interface UserService {
    ApiResponse registerUser(RegisterDto registerDto);

    User findUserByName(String email);


    ApiResponse addRoleToUser(String email, Role role);
}
