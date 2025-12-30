package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentCreateRequestDTO;
import com.workintech.twitter.dto.request.CommentUpdateRequestDTO;
import com.workintech.twitter.dto.response.CommentResponseDTO;
import com.workintech.twitter.entity.Comment;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.ForbiddenException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.CommentRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public CommentResponseDTO createComment(Long authUserId, CommentCreateRequestDTO request) {

        User user = userRepository.findById(authUserId)
                .orElseThrow(() -> new NotFoundException("User not found: " + authUserId));

        Tweet tweet = tweetRepository.findById(request.getTweetId())
                .orElseThrow(() -> new NotFoundException("Tweet not found: " + request.getTweetId()));

        Comment comment = Comment.builder()
                .user(user)
                .tweet(tweet)
                .content(request.getContent())
                .build();

        Comment saved = commentRepository.save(comment);


        entityManager.flush();
        entityManager.refresh(saved);

        return toResponse(saved);
    }

    @Override
    @Transactional
    public CommentResponseDTO updateComment(Long authUserId, Long commentId, CommentUpdateRequestDTO request) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found: " + commentId));

        Long commentOwnerId = comment.getUser().getId();
        if (!commentOwnerId.equals(authUserId)) {
            throw new ForbiddenException("Only comment owner can update this comment.");
        }

        comment.setContent(request.getContent());
        comment.setUpdatedAt(OffsetDateTime.now());

        Comment saved = commentRepository.save(comment);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteComment(Long authUserId, Long commentId) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found: " + commentId));

        Long commentOwnerId = comment.getUser().getId();
        Long tweetOwnerId = comment.getTweet().getUser().getId();

        if (!(authUserId.equals(commentOwnerId) || authUserId.equals(tweetOwnerId))) {
            throw new ForbiddenException("Only tweet owner or comment owner can delete this comment.");
        }

        commentRepository.delete(comment);
    }

    private CommentResponseDTO toResponse(Comment comment) {
        return CommentResponseDTO.builder()
                .id(comment.getId())
                .tweetId(comment.getTweet().getId())
                .userId(comment.getUser().getId())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }
}
