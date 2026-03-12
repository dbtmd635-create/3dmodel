package com.example.dbackend.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;    // 로그인 이메일
    private String password; // 로그인 비밀번호
}