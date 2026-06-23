package org.example.videitos.entity;

import java.time.LocalDateTime;

import org.example.videitos.entity.keys.CommentId;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="comments")
@Data
public class Comment {


    @EmbeddedId
    private CommentId id;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name="user_id")
    private User user;


    @ManyToOne
    @MapsId("videoId")
    @JoinColumn(name="video_id")
    private Video video;


    private String content;

    private LocalDateTime createdAt;
    


    




    
}
