package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LikeRequestDTO {

    @NotNull(message = "tweetId zorunludur")
    private Long tweetId;
}
