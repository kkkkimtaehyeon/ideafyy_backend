package com.kth.softlaunchers.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record LoginRequest(
       @Email @NotBlank String email,
       @NotBlank @Length(min = 13, max = 25) String password
) {
}
