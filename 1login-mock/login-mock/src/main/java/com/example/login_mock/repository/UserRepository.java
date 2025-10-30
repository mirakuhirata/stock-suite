package com.example.login_mock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.login_mock.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}
