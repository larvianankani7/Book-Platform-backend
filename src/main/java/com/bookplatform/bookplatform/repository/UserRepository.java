package com.bookplatform.bookplatform.repository;

import com.bookplatform.bookplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}