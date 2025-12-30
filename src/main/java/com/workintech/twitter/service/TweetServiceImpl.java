package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetCreateRequestDTO;
import com.workintech.twitter.dto.request.TweetUpdateRequestDTO;
import com.workintech.twitter.dto.response.TweetResponseDTO;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class TweetServiceImpl implements TweetService {

    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;
    private final EntityManager entityManager;

    public TweetServiceImpl(TweetRepository tweetRepository, UserRepository userRepository, EntityManager entityManager) {
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public TweetResponseDTO createTweet(Long authUserId, TweetCreateRequestDTO request) {
        User user = userRepository.findById(authUserId)
                .orElseThrow(() -> new NotFoundException("User not found: " + authUserId));

        Tweet tweet = Tweet.builder()
                .user(user)
                .content(request.getContent())
                .build();

        Tweet saved = tweetRepository.save(tweet);

        entityManager.flush();
        entityManager.refresh(saved);

        return toResponse(saved);
    }

    @Override
    public List<TweetResponseDTO> findTweetsByUserId(Long userId) {
        return tweetRepository.findAllByUser_Id(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public TweetResponseDTO findTweetById(Long tweetId) {
        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));

        return toResponse(tweet);
    }

    @Override
    public TweetResponseDTO updateTweet(Long authUserId, Long tweetId, TweetUpdateRequestDTO request) {
        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));


        if (!tweet.getUser().getId().equals(authUserId)) {
            throw new ForbiddenException("Forbidden: only owner can update this tweet");
        }

        tweet.setContent(request.getContent());


        tweet.setUpdatedAt(OffsetDateTime.now());

        Tweet saved = tweetRepository.save(tweet);
        return toResponse(saved);
    }

    @Override
    public void deleteTweet(Long authUserId, Long tweetId) {
        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));


        if (!tweet.getUser().getId().equals(authUserId)) {
            throw new ForbiddenException("Forbidden: only owner can delete this tweet");
        }

        tweetRepository.delete(tweet);
    }

    private TweetResponseDTO toResponse(Tweet tweet) {
        return TweetResponseDTO.builder()
                .id(tweet.getId())
                .userId(tweet.getUser().getId())
                .content(tweet.getContent())
                .createdAt(tweet.getCreatedAt())
                .updatedAt(tweet.getUpdatedAt())
                .build();
    }
}
