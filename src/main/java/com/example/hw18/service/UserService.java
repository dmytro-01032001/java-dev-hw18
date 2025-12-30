package com.example.hw18.service;

import com.example.hw18.model.User;
import com.example.hw18.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;

    public User findByUsername(String username) {
        Optional<User> user = repository.findById(username);

        if (user.isEmpty()) {
            return null;
        }

        return user.get();
    }

    public User saveUser(User user) {
        return repository.save(user);
    }
}

