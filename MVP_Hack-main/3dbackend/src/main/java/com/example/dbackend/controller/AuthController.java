package com.example.dbackend.controller;

import com.example.dbackend.dto.LoginRequest;
import com.example.dbackend.dto.SignupRequest;
import com.example.dbackend.entity.User;
import com.example.dbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") // React 포트 허용
public class AuthController {

    private final UserRepository userRepository;

    // 1. 회원가입 API
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        // 이미 가입된 이메일인지 확인
        if (userRepository.findByUsername(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "이미 가입된 이메일입니다."));
        }

        // 새 사용자 생성 (DB 저장)
        User user = User.builder()
                .username(request.getEmail())    // 이메일을 ID로 사용
                .password(request.getPassword()) // 비밀번호
                .nickname(request.getUsername()) // 이름을 닉네임으로
                .build();

        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "회원가입 성공!"));
    }

    // 2. 로그인 API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // 이메일로 사용자 찾기
        Optional<User> userOptional = userRepository.findByUsername(request.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // 비밀번호 확인 (단순 문자열 비교)
            if (user.getPassword().equals(request.getPassword())) {
                // 로그인 성공! (프론트엔드에 사용자 정보 전달)
                Map<String, Object> response = new HashMap<>();
                response.put("message", "로그인 성공");
                response.put("name", user.getNickname());
                return ResponseEntity.ok(response);
            }
        }

        // 로그인 실패
        return ResponseEntity.status(401).body(Map.of("message", "이메일 또는 비밀번호가 틀렸습니다."));
    }
}