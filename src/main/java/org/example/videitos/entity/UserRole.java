package org.example.videitos.entity;

import org.example.videitos.entity.keys.UserRoleId;

import jakarta.persistence.*;

@Entity
@Table(name="user_roles")
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;



}