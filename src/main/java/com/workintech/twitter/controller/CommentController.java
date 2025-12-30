package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.CommentCreateRequestDTO;
import com.workintech.twitter.dto.request.CommentUpdateRequestDTO;
import com.workintech.twitter.dto.response.CommentResponseDTO;
import com.workintech.twitter.security.JwtUserPrincipal;
import com.workintech.twitter.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // http://localhost:3000/comment/  [POST]
    @PostMapping("/comment/")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDTO createComment(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @Valid @RequestBody CommentCreateRequestDTO request
    ) {
        return commentService.createComment(principal.userId(), request);
    }

    // http://localhost:3000/comment/{id} [PUT]
    @PutMapping("/comment/{id}")
    public CommentResponseDTO updateComment(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long id,
            @Valid @RequestBody CommentUpdateRequestDTO request
    ) {
        return commentService.updateComment(principal.userId(), id, request);
    }

    // http://localhost:3000/comment/{id} [DELETE]
    @DeleteMapping("/comment/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long id
    ) {
        commentService.deleteComment(principal.userId(), id);
    }
}
