package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.TweetCreateRequestDTO;
import com.workintech.twitter.dto.request.TweetUpdateRequestDTO;
import com.workintech.twitter.dto.response.TweetResponseDTO;
import com.workintech.twitter.security.JwtUserPrincipal;
import com.workintech.twitter.service.TweetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TweetController {

    private final TweetService tweetService;

    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    // http://localhost:3000/tweet [POST]
    @PostMapping("/tweet")
    @ResponseStatus(HttpStatus.CREATED)
    public TweetResponseDTO createTweet(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @Valid @RequestBody TweetCreateRequestDTO request
    ) {
        return tweetService.createTweet(principal.userId(), request);
    }

    // http://localhost:3000/tweet/findByUserId [GET]
    @GetMapping("/tweet/findByUserId")
    public List<TweetResponseDTO> findByUserId(@RequestParam Long userId) {
        return tweetService.findTweetsByUserId(userId);
    }

    // http://localhost:3000/tweet/findById [GET]
    @GetMapping("/tweet/findById")
    public TweetResponseDTO findById(@RequestParam Long id) {
        return tweetService.findTweetById(id);
    }

    // http://localhost:3000/tweet/:id [PUT]
    @PutMapping("/tweet/{id}")
    public TweetResponseDTO updateTweet(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long id,
            @Valid @RequestBody TweetUpdateRequestDTO request
    ) {
        return tweetService.updateTweet(principal.userId(), id, request);
    }

    // http://localhost:3000/tweet/:id [DELETE]
    @DeleteMapping("/tweet/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTweet(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long id
    ) {
        tweetService.deleteTweet(principal.userId(), id);
    }
}
