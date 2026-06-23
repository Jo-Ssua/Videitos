package org.example.videitos.entity;


import java.time.LocalDateTime;

import org.example.videitos.entity.keys.ReactionId;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name="reactions")
@Data
public class Reaction {


    @EmbeddedId
    private ReactionId id;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name="user_id")
    private User user;


    @ManyToOne
    @MapsId("videoId")
    @JoinColumn(name="video_id")
    private Video video;

    private String type;

    private LocalDateTime createdAt;
    
}
