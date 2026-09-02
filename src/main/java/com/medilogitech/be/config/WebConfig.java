package com.medilogitech.be.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
            .allowedOrigins(
            	"http://localhost:5173",	
                "http://localhost:3001",
                "http://13.125.244.34",   // AWS Front URL
                "http://yourdomain.com",       // 도메인 있을 경우
                "http://13.125.244.34:80",
                "http://13.125.244.34:3000" // 혹시 로컬 리액트도 호출하면
            )
            .allowedMethods("GET","POST","PUT","PATCH","DELETE","OPTIONS")
            .allowedHeaders("*")
            .allowCredentials(true);
    }
    
    
    
}