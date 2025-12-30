package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CommentCreateRequestDTO {

    @NotNull
    private Long tweetId;

    @NotBlank
    @Size(min = 1, max = 280)
    private String content;

    public CommentCreateRequestDTO() {}

    public CommentCreateRequestDTO(Long tweetId, String content) {
        this.tweetId = tweetId;
        this.content = content;
    }

    public Long getTweetId() {
        return tweetId;
    }

    public void setTweetId(Long tweetId) {
        this.tweetId = tweetId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
