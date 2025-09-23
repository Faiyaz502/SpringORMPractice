package com.example.CRUD.Entity;

import com.example.CRUD.Config.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity

@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Student extends BaseEntity {



    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be 2-50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be 2-50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;


    private String address ;

    @Size(min = 11 ,max = 11, message = "Phone Number Should be 11 digits")
    private String phone ;


    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;  // Date of Birth


    @ManyToOne
    @JoinColumn(name = "department_id")
//    @JsonIgnoreProperties("students")
    @ToString.Exclude
    private Department department;


    @ManyToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )

    @ToString.Exclude
    private Set<Course> courses = new HashSet<>();















}
