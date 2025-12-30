package com.workintech.twitter.service;

public interface LikeService {
    void likeTweet(Long authUserId, Long tweetId);
    void dislikeTweet(Long authUserId, Long tweetId);
}
