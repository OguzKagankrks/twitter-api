package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {

    @NotBlank(message = "username zorunludur")
    @Size(min = 3, max = 50, message = "username 3-50 karakter olmalı")
    private String username;

    @NotBlank(message = "email zorunludur")
    @Email(message = "email formatı geçersiz")
    private String email;

    @NotBlank(message = "password zorunludur")
    @Size(min = 6, max = 100, message = "password 6-100 karakter olmalı")
    private String password;
}
