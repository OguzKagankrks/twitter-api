package com.workintech.twitter.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {

    private String token;
    private String tokenType; // "Bearer"
    private Long userId;
    private String username;
    private String role;
}
