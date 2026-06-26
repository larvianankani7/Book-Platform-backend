package com.bookplatform.bookplatform.service;

import com.bookplatform.bookplatform.entity.User;
import com.bookplatform.bookplatform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;

    public AdminService(
            UserRepository userRepository
    ) {
        this.userRepository =
                userRepository;
    }

    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    public void deleteUser(
            Long userId
    ) {

        userRepository.deleteById(
                userId
        );
    }
}