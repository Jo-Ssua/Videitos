package org.example.videitos.entity.keys;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class RolePolicyId{

    @Column(name = "role_id")
    private Integer roleId;

    @Column(name = "policy_id")
    private Integer policyId;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if( o instanceof RolePolicyId that){
            return this.roleId.equals(that.roleId) && this.policyId.equals(that.policyId);

        }else{
            return false;
        }
        
    }


    @Override
    public int hashCode() {
        return Objects.hash(roleId, policyId);
    }


}