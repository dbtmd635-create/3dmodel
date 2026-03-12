package com.example.dbackend.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String email;     // 프론트에서 보낸 이메일
    private String password;  // 비밀번호
    private String username;  // 이름 (프론트엔드가 'name'을 'username' 키로 보냄)
    private String studentId; // 학번 (필요 시 사용, 현재는 저장 안 함)
}