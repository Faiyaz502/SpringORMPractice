package com.example.CRUD.Entity;

import com.example.CRUD.Config.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(nullable = false,unique = true)
    private String userName ;

    @OneToOne(mappedBy = "user",
    cascade = CascadeType.ALL ,
            orphanRemoval = true ,
            fetch = FetchType.LAZY
    )
    private Profile profile ;

    public void setProfile(Profile profile){
        this.profile = profile ;
        if(profile != null){
            profile.setUser(this);
        }
    }




}
