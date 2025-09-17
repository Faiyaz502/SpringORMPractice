package com.example.CRUD.Config;

import jakarta.persistence.*;
import lombok.Data;
import lombok.extern.apachecommons.CommonsLog;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@MappedSuperclass
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(updatable = false)
    private LocalDateTime created_at;

    private LocalDateTime update_at;

    private Boolean active ;


    private String create_by;
    private String updated_by;

    @PrePersist
    protected void OnCreate() {

        this.created_at = LocalDateTime.now();

        this.update_at = LocalDateTime.now();

        this.active = true;

    }

    @PreUpdate
    protected void OnUpdate() {

        this.update_at = LocalDateTime.now();

    }





}
