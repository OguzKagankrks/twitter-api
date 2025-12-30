package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LikeRequestDTO;
import com.workintech.twitter.security.JwtUserPrincipal;
import com.workintech.twitter.service.LikeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    // http://localhost:3000/like/ [POST]
    @PostMapping("/like/")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void like(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @Valid @RequestBody LikeRequestDTO request
    ) {
        likeService.likeTweet(principal.userId(), request.getTweetId());
    }

    // http://localhost:3000/dislike/ [POST]
    @PostMapping("/dislike/")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dislike(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @Valid @RequestBody LikeRequestDTO request
    ) {
        likeService.dislikeTweet(principal.userId(), request.getTweetId());
    }
}
