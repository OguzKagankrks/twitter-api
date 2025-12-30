package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentCreateRequestDTO;
import com.workintech.twitter.dto.request.CommentUpdateRequestDTO;
import com.workintech.twitter.dto.response.CommentResponseDTO;

public interface CommentService {

    CommentResponseDTO createComment(Long authUserId, CommentCreateRequestDTO request);

    CommentResponseDTO updateComment(Long authUserId, Long commentId, CommentUpdateRequestDTO request);

    void deleteComment(Long authUserId, Long commentId);
}