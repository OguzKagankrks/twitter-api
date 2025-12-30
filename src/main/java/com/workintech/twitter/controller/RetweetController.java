package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.RetweetRequestDTO;
import com.workintech.twitter.dto.response.RetweetResponseDTO;
import com.workintech.twitter.security.JwtUserPrincipal;
import com.workintech.twitter.service.RetweetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class RetweetController {

    private final RetweetService retweetService;

    // http://localhost:3000/retweet/ [POST]
    @PostMapping("/retweet/")
    @ResponseStatus(HttpStatus.CREATED)
    public RetweetResponseDTO retweet(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @Valid @RequestBody RetweetRequestDTO request
    ) {
        return retweetService.retweet(principal.userId(), request.getTweetId());
    }

    // http://localhost:3000/retweet/{id} [DELETE]
    @DeleteMapping("/retweet/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRetweet(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long id
    ) {
        retweetService.deleteRetweet(principal.userId(), id);
    }
}
