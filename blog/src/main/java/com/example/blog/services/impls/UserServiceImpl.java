package com.example.blog.services.impls;


import com.example.blog.dtos.auth.RegisterDto;
import com.example.blog.models.Role;
import com.example.blog.models.User;
import com.example.blog.payloads.ApiResponse;
import com.example.blog.repositories.UserRepository;
import com.example.blog.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse registerUser(RegisterDto registerDto) {

        try {
            User findUser = userRepository.findByEmail(registerDto.getEmail());
            if (findUser != null){
                return new ApiResponse("User already exist.", false, HttpStatus.OK);
            }

            String password = passwordEncoder.encode(registerDto.getPassword());
            User user = new User();
            user.setEmail(registerDto.getEmail());
            user.setFirstName(registerDto.getFirstName());
            user.setLastName(registerDto.getLastName());
            user.setPassword(password);
            userRepository.save(user);
            return new ApiResponse("User registered successfully", true, HttpStatus.CREATED);

        }catch (Exception e){
            return new ApiResponse(e.getMessage(), false, HttpStatus.BAD_REQUEST);
        }

    }

    public User findUserByName(String username) {
        return userRepository.findByEmail(username);
    }

    @Override
    public ApiResponse addRoleToUser(String email, Role role) {
        try {
            User user = userRepository.findByEmail(email);
            Set<Role> roles = user.getRoles();
            roles.add(role);
            userRepository.save(user);
            return new ApiResponse("Role assigned successfully", true, HttpStatus.OK);
        }catch (Exception e){
            return new ApiResponse(e.getMessage(), false, HttpStatus.BAD_REQUEST);
        }
    }


}