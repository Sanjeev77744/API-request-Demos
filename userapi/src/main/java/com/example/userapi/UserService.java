package com.example.userapi;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    private String hashPassword(String plainText) {
        return "hashed_" + new StringBuilder(plainText).reverse();
    }

    public UserResponse createUser(UserSignupRequest request) {
        User newUser = new User();
        newUser.setId(idCounter.incrementAndGet());
        newUser.setCreatedAt(LocalDateTime.now());
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setHashedPassword(hashPassword(request.getPassword())); // Calls the fixed method
        users.put(newUser.getId(), newUser);
        UserResponse response = new UserResponse();
        response.setId(newUser.getId());
        response.setUsername(newUser.getUsername());
        response.setEmail(newUser.getEmail());
        response.setCreatedAt(newUser.getCreatedAt());
        return response;
    }
    public UserResponse getUserById(long id) {
        User user = users.get(id);

        if (user == null) {
            return null; // Not found
        }

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}