package org.example.videitos.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="videos")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    private String title;

    private String description;

    private String url;

    private LocalDateTime updatedAt;
    
}
