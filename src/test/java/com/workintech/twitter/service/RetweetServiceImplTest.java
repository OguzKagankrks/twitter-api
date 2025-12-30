package com.workintech.twitter.service;

import com.workintech.twitter.entity.Retweet;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ConflictException;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.repository.RetweetRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RetweetServiceImplTest {

    @Mock RetweetRepository retweetRepository;
    @Mock TweetRepository tweetRepository;
    @Mock UserRepository userRepository;
    @Mock EntityManager entityManager;

    @InjectMocks RetweetServiceImpl retweetService;

    @Test
    void retweet_whenAlreadyRetweeted_shouldThrowConflict() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(new User()));
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(new Tweet()));
        when(retweetRepository.existsByUser_IdAndTweet_Id(1L, 7L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> retweetService.retweet(1L, 7L));

        verify(retweetRepository, never()).save(any());
        verify(entityManager, never()).flush();
    }

    @Test
    void retweet_shouldSaveAndFlushRefresh() {
        User user = new User(); user.setId(1L);
        Tweet tweet = new Tweet(); tweet.setId(7L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(tweet));
        when(retweetRepository.existsByUser_IdAndTweet_Id(1L, 7L)).thenReturn(false);

        when(retweetRepository.save(any(Retweet.class))).thenAnswer(inv -> {
            Retweet r = inv.getArgument(0);
            r.setId(10L);
            r.setCreatedAt(OffsetDateTime.now());
            return r;
        });

        var res = retweetService.retweet(1L, 7L);

        assertEquals(10L, res.getId());
        assertEquals(7L, res.getTweetId());
        assertEquals(1L, res.getUserId());
        assertNotNull(res.getCreatedAt());

        verify(entityManager).flush();
        verify(entityManager).refresh(any(Retweet.class));
    }

    @Test
    void deleteRetweet_whenNotOwner_shouldThrowForbidden() {
        User owner = new User(); owner.setId(2L);

        Retweet rt = new Retweet();
        rt.setId(5L);
        rt.setUser(owner);

        when(retweetRepository.findById(5L)).thenReturn(Optional.of(rt));

        assertThrows(ForbiddenException.class, () -> retweetService.deleteRetweet(1L, 5L));

        verify(retweetRepository, never()).delete(any());
    }
}
