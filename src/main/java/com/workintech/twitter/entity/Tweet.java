package com.workintech.twitter.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "tweets", schema = "public")
@Getter
@Setter
@NoArgsConstructor
public class Tweet {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

    @NotBlank
    @Size(min = 1, max = 280)
    @Column(name = "content", nullable = false, length = 280)
     private String content;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "updated_at", nullable = false, insertable = false)
    private OffsetDateTime updatedAt;

    @Builder
    public Tweet(User user, String content) {
        this.user = user;
        this.content = content;
    }
}
