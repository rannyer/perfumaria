package com.example.aula03.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer()
        {
            @Override
            public void addCorsMappings (CorsRegistry registry){
                registry.addMapping("/**")
                        .allowedHeaders("*")
                        .allowedMethods("GET","POST","PUT","OPTIONS")
                        .allowedOrigins("http://localhost:4200")
                        .allowCredentials(true);
            }
        };

    }
}
