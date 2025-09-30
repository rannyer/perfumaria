package com.example.aula03.dtos;

import com.example.aula03.models.UserRole;

public record RegisterDTO(String login, String password, UserRole role) {
}
