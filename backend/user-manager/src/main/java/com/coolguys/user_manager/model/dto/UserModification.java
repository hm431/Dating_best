package com.coolguys.user_manager.model.dto;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder 
public record UserModification(
    String userName,
    
    @NotEmpty(message = "Email is required")
    @Email(message = "Invalid email")
    String email,
    
    List<Integer> tags
) {
    
}
