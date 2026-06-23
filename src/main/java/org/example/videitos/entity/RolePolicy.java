package org.example.videitos.entity;

import org.example.videitos.entity.keys.RolePolicyId;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="role_policies")
@Data
public class RolePolicy {

    @EmbeddedId
    private RolePolicyId id;

    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne
    @MapsId("policyId")
    @JoinColumn(name = "policy_id")
    private Policy policy;



}