package com.workintech.twitter.service;

import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.TweetLike;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ConflictException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.TweetLikeRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LikeServiceImplTest {

    @Mock TweetLikeRepository tweetLikeRepository;
    @Mock TweetRepository tweetRepository;
    @Mock UserRepository userRepository;

    @InjectMocks LikeServiceImpl likeService;

    @Test
    void likeTweet_whenAlreadyLiked_shouldThrowConflict() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(new User()));
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(new Tweet()));
        when(tweetLikeRepository.existsByUser_IdAndTweet_Id(1L, 7L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> likeService.likeTweet(1L, 7L));

        verify(tweetLikeRepository, never()).save(any());
    }

    @Test
    void dislikeTweet_whenLikeNotFound_shouldThrowNotFound() {
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(new Tweet()));
        when(tweetLikeRepository.findByUser_IdAndTweet_Id(1L, 7L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> likeService.dislikeTweet(1L, 7L));
    }

    @Test
    void dislikeTweet_whenLikeExists_shouldDelete() {
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(new Tweet()));

        TweetLike like = new TweetLike();
        like.setId(22L);

        when(tweetLikeRepository.findByUser_IdAndTweet_Id(1L, 7L)).thenReturn(Optional.of(like));

        likeService.dislikeTweet(1L, 7L);

        verify(tweetLikeRepository).delete(like);
    }
}
