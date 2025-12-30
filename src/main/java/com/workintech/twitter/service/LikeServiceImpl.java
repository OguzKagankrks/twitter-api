package com.workintech.twitter.service;

import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.TweetLike;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ConflictException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.TweetLikeRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final TweetLikeRepository tweetLikeRepository;
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void likeTweet(Long authUserId, Long tweetId) {

        // User var mı?
        User user = userRepository.findById(authUserId)
                .orElseThrow(() -> new NotFoundException("User not found: " + authUserId));

        // Tweet var mı?
        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));


        boolean exists = tweetLikeRepository.existsByUser_IdAndTweet_Id(authUserId, tweetId);
        if (exists) {
            throw new ConflictException("Already liked.");
        }

        TweetLike like = new TweetLike();
        like.setUser(user);
        like.setTweet(tweet);

        tweetLikeRepository.save(like);
    }

    @Override
    @Transactional
    public void dislikeTweet(Long authUserId, Long tweetId) {


        tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));

        TweetLike like = tweetLikeRepository.findByUser_IdAndTweet_Id(authUserId, tweetId)
                .orElseThrow(() -> new NotFoundException("Like not found for userId=" + authUserId + " and tweetId=" + tweetId));

        tweetLikeRepository.delete(like);
    }
}
