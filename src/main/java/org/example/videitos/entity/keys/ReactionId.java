package org.example.videitos.entity.keys;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ReactionId {

    @Column(name = "video_id")
    private Integer videoId;

    @Column(name = "user_id")
    private Integer userId;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if( o instanceof ReactionId that){
            return this.videoId.equals(that.videoId) && this.userId.equals(that.userId);

        }else{
            return false;
        }
        
    }


    @Override
    public int hashCode() {
        return Objects.hash(videoId, userId);
    }


    




    
}
