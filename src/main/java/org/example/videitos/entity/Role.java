package org.example.videitos.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="roles")
public class Role{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;


    @OneToMany(mappedBy="role", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RolePolicy> rolePolicies; 
    
    @OneToMany(mappedBy="role", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserRole> userRoles;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RolePolicy> getRolePolicies() {
        return rolePolicies;
    }

    public void setRolePolicies(List<RolePolicy> rolePolicies) {
        this.rolePolicies = rolePolicies;
    }

    public List<UserRole> getUserRoles() {
        return userRoles;
    }

    public void setUserRoles(List<UserRole> userRoles) {
        this.userRoles = userRoles;
    }

    


    

}