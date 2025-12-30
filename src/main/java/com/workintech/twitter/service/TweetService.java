package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetCreateRequestDTO;
import com.workintech.twitter.dto.request.TweetUpdateRequestDTO;
import com.workintech.twitter.dto.response.TweetResponseDTO;

import java.util.List;

public interface TweetService {

    TweetResponseDTO createTweet(Long authUserId, TweetCreateRequestDTO request);

    List<TweetResponseDTO> findTweetsByUserId(Long userId);

    TweetResponseDTO findTweetById(Long tweetId);

    TweetResponseDTO updateTweet(Long authUserId, Long tweetId, TweetUpdateRequestDTO request);

    void deleteTweet(Long authUserId, Long tweetId);
}
