package com.workintech.twitter.service;

import com.workintech.twitter.dto.response.RetweetResponseDTO;

public interface RetweetService {

    RetweetResponseDTO retweet(Long authUserId, Long tweetId);

    void deleteRetweet(Long authUserId, Long retweetId);
}