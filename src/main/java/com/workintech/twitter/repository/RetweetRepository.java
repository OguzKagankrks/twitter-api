package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Retweet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RetweetRepository extends JpaRepository<Retweet, Long> {

    boolean existsByUser_IdAndTweet_Id(Long userId, Long tweetId);

    Optional<Retweet> findByUser_IdAndTweet_Id(Long userId, Long tweetId);
}
