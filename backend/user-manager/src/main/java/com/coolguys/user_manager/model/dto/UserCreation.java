package com.coolguys.user_manager.model.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder 
public record UserCreation(
    @NotBlank(message = "User name is required")
    String userName,

    @NotBlank(message = "Email is required")
    String email,
    
    List<Integer> tags
) {
    
}
