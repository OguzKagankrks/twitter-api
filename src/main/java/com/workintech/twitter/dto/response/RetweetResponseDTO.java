package com.workintech.twitter.dto.response;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RetweetResponseDTO {

    private Long id;
    private Long tweetId;
    private Long userId;
    private OffsetDateTime createdAt;
}
