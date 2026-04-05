package com.finance.service;

import com.finance.entity.User;
import com.finance.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User findByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }
}