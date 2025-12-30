package com.workintech.twitter.service;

import com.workintech.twitter.dto.response.RetweetResponseDTO;
import com.workintech.twitter.entity.Retweet;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ConflictException;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.RetweetRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RetweetServiceImpl implements RetweetService {

    private final RetweetRepository retweetRepository;
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public RetweetResponseDTO retweet(Long authUserId, Long tweetId) {

        User user = userRepository.findById(authUserId)
                .orElseThrow(() -> new NotFoundException("User not found: " + authUserId));

        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + tweetId));

        boolean exists = retweetRepository.existsByUser_IdAndTweet_Id(authUserId, tweetId);
        if (exists) {
            throw new ConflictException("Already retweeted.");
        }

        Retweet rt = new Retweet();
        rt.setUser(user);
        rt.setTweet(tweet);

        Retweet saved = retweetRepository.save(rt);


        entityManager.flush();
        entityManager.refresh(saved);

        return toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteRetweet(Long authUserId, Long retweetId) {

        Retweet rt = retweetRepository.findById(retweetId)
                .orElseThrow(() -> new NotFoundException("Retweet not found: " + retweetId));

        Long ownerId = rt.getUser().getId();
        if (!ownerId.equals(authUserId)) {
            throw new ForbiddenException("Only retweet owner can delete this retweet.");
        }

        retweetRepository.delete(rt);
    }

    private RetweetResponseDTO toResponse(Retweet rt) {
        return RetweetResponseDTO.builder()
                .id(rt.getId())
                .tweetId(rt.getTweet().getId())
                .userId(rt.getUser().getId())
                .createdAt(rt.getCreatedAt())
                .build();
    }
}
