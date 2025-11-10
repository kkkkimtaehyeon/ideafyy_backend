package com.kth.softlaunchers.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record SignUpRequest(
        @NotBlank @Email String email,
        @NotBlank @Length(min = 5, max = 20) String username,
        @NotBlank @Length(min = 8, max = 25) String password
) {
}
