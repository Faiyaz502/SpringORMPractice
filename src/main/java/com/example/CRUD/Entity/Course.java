package com.example.CRUD.Entity;

import com.example.CRUD.Config.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Course extends BaseEntity {



    private String name ;


    @ManyToMany(mappedBy = "courses")
    private Set<Student> students = new HashSet<>();




}
