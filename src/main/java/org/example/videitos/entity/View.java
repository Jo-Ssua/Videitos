package org.example.videitos.entity;


import java.time.LocalDateTime;

import org.example.videitos.entity.keys.ViewId;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="views")
@Data
public class View {

    @EmbeddedId
    private ViewId id;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name="user_id")
    private User user;


    @ManyToOne
    @MapsId("videoId")
    @JoinColumn(name="video_id")
    private Video video;

    private LocalDateTime viewedAt;
    
}
