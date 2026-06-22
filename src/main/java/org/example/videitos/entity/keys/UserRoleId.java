package org.example.videitos.entity.keys;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class UserRoleId{

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "role_id")
    private Integer roleId;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if( o instanceof UserRoleId that){
            return this.userId.equals(that.userId) && this.roleId.equals(that.roleId);

        }else{
            return false;
        }
        
    }


    @Override
    public int hashCode() {
        return Objects.hash(userId,roleId);
    }


}