package com.example.dbackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username; // 로그인 아이디 (이메일 저장)

    @Column(nullable = false)
    private String password; // 비밀번호

    private String nickname; // 사용자 이름 (화면 표시용)
}