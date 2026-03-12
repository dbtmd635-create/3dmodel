package com.example.dbackend.repository;

import com.example.dbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // 이메일(username)로 회원 정보를 찾는 기능
    Optional<User> findByUsername(String username);
}