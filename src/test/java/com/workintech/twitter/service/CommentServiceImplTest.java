package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentCreateRequestDTO;
import com.workintech.twitter.dto.request.CommentUpdateRequestDTO;
import com.workintech.twitter.entity.Comment;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.CommentRepository;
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
class CommentServiceImplTest {

    @Mock CommentRepository commentRepository;
    @Mock TweetRepository tweetRepository;
    @Mock UserRepository userRepository;
    @Mock EntityManager entityManager;

    @InjectMocks CommentServiceImpl commentService;

    @Test
    void createComment_shouldSaveAndFlushRefresh() {
        Long authUserId = 1L;

        CommentCreateRequestDTO req = new CommentCreateRequestDTO();
        req.setTweetId(7L);
        req.setContent("ilk yorum");

        User user = new User();
        user.setId(authUserId);

        Tweet tweet = new Tweet();
        tweet.setId(7L);

        when(userRepository.findById(authUserId)).thenReturn(Optional.of(user));
        when(tweetRepository.findById(7L)).thenReturn(Optional.of(tweet));

        when(commentRepository.save(any(Comment.class))).thenAnswer(inv -> {
            Comment c = inv.getArgument(0);
            c.setId(10L);
            c.setCreatedAt(OffsetDateTime.now());
            c.setUpdatedAt(OffsetDateTime.now());
            return c;
        });

        var res = commentService.createComment(authUserId, req);

        assertEquals(10L, res.getId());
        assertEquals(7L, res.getTweetId());
        assertEquals(1L, res.getUserId());
        assertEquals("ilk yorum", res.getContent());

        verify(entityManager).flush();
        verify(entityManager).refresh(any(Comment.class));
    }

    @Test
    void updateComment_whenNotOwner_shouldThrowForbidden() {
        Long authUserId = 1L;
        Long commentId = 5L;

        User owner = new User();
        owner.setId(2L); // farklı

        Comment comment = new Comment();
        comment.setId(commentId);
        comment.setUser(owner);

        when(commentRepository.findById(commentId)).thenReturn(Optional.of(comment));

        CommentUpdateRequestDTO req = new CommentUpdateRequestDTO();
        req.setContent("güncelle");

        assertThrows(ForbiddenException.class, () ->
                commentService.updateComment(authUserId, commentId, req)
        );

        verify(commentRepository, never()).save(any());
    }

    @Test
    void deleteComment_whenNeitherTweetOwnerNorCommentOwner_shouldThrowForbidden() {
        Long authUserId = 9L;
        Long commentId = 5L;

        User commentOwner = new User();
        commentOwner.setId(1L);

        User tweetOwner = new User();
        tweetOwner.setId(2L);

        Tweet tweet = new Tweet();
        tweet.setId(7L);
        tweet.setUser(tweetOwner);

        Comment comment = new Comment();
        comment.setId(commentId);
        comment.setUser(commentOwner);
        comment.setTweet(tweet);

        when(commentRepository.findById(commentId)).thenReturn(Optional.of(comment));

        assertThrows(ForbiddenException.class, () ->
                commentService.deleteComment(authUserId, commentId)
        );

        verify(commentRepository, never()).delete(any());
    }

    @Test
    void deleteComment_whenCommentNotFound_shouldThrowNotFound() {
        when(commentRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> commentService.deleteComment(1L, 999L));
    }
}