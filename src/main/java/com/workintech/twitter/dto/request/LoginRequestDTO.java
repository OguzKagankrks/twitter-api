package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDTO {

    @NotBlank(message = "username zorunludur")
    private String username;

    @NotBlank(message = "password zorunludur")
    private String password;
}
