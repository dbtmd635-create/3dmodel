package com.example.dbackend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(
                        "http://localhost:5173",      // 로컬 개발용
                        "http://202.31.246.226",      // 서버 IP 주소
                        "http://algo8.duckdns.org",   // 👈 [추가됨] 님이 쓰는 도메인
                        "https://algo8.duckdns.org"   // 혹시 나중에 보안 적용할 때 대비
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}