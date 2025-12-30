package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetCreateRequestDTO;
import com.workintech.twitter.dto.request.TweetUpdateRequestDTO;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TweetServiceImplTest {

    @Mock
    TweetRepository tweetRepository;

    @Mock
    UserRepository userRepository;

    @Mock
    EntityManager entityManager;

    @InjectMocks
    TweetServiceImpl tweetService; // <-- sende sınıf adı farklıysa burayı düzelt

    @Test
    void createTweet_shouldSaveAndFlushRefresh() {
        Long authUserId = 1L;

        TweetCreateRequestDTO req = new TweetCreateRequestDTO();
        req.setContent("hello");

        User user = new User();
        user.setId(authUserId);

        when(userRepository.findById(authUserId)).thenReturn(Optional.of(user));

        // save'e verilen tweet'i yakalayıp "DB sonrası gibi" id/timestamp set edelim
        when(tweetRepository.save(any(Tweet.class))).thenAnswer(inv -> {
            Tweet t = inv.getArgument(0);
            t.setId(10L);
            t.setCreatedAt(OffsetDateTime.now());
            t.setUpdatedAt(OffsetDateTime.now());
            return t;
        });

        var res = tweetService.createTweet(authUserId, req);

        assertNotNull(res);
        assertEquals(10L, res.getId());
        assertEquals(authUserId, res.getUserId());
        assertEquals("hello", res.getContent());

        verify(entityManager).flush();
        // refresh çağrıldı mı?
        verify(entityManager).refresh(any(Tweet.class));

        // gerçekten user bağlandı mı?
        ArgumentCaptor<Tweet> captor = ArgumentCaptor.forClass(Tweet.class);
        verify(tweetRepository).save(captor.capture());
        assertEquals(authUserId, captor.getValue().getUser().getId());
    }

    @Test
    void updateTweet_whenNotOwner_shouldThrowForbidden() {
        Long authUserId = 1L;
        Long tweetId = 7L;

        User owner = new User();
        owner.setId(2L); // farklı owner

        Tweet tweet = new Tweet();
        tweet.setId(tweetId);
        tweet.setUser(owner);

        when(tweetRepository.findById(tweetId)).thenReturn(Optional.of(tweet));

        TweetUpdateRequestDTO req = new TweetUpdateRequestDTO();
        req.setContent("new content");

        assertThrows(ForbiddenException.class, () ->
                tweetService.updateTweet(authUserId, tweetId, req)
        );

        verify(tweetRepository, never()).save(any());
    }

    @Test
    void deleteTweet_whenOwner_shouldDelete() {
        Long authUserId = 1L;
        Long tweetId = 7L;

        User owner = new User();
        owner.setId(authUserId);

        Tweet tweet = new Tweet();
        tweet.setId(tweetId);
        tweet.setUser(owner);

        when(tweetRepository.findById(tweetId)).thenReturn(Optional.of(tweet));

        tweetService.deleteTweet(authUserId, tweetId);

        verify(tweetRepository).delete(tweet);
    }

    @Test
    void findTweetById_whenNotFound_shouldThrowNotFound() {
        Long tweetId = 999L;

        when(tweetRepository.findById(tweetId)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> tweetService.findTweetById(tweetId));
    }
}
