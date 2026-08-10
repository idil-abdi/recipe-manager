package com.example.recipe_manager.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SignRequest {
    private String username;
    private String email;
    private String password;
}
