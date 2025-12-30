package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentUpdateRequestDTO {

    @NotBlank(message = "content boş olamaz")
    @Size(max = 280, message = "content en fazla 280 karakter olabilir")
    private String content;
}