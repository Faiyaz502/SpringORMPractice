package com.example.CRUD.Entity;

import com.example.CRUD.Config.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "profiles")
public class Profile extends BaseEntity {

    private String firstName ;

    private String lastName ;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user ;

}
