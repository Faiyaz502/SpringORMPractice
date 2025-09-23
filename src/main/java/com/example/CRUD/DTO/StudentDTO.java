package com.example.CRUD.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.Set;
@Data
public class StudentDTO {

    private Long id ;
    private String firstName ;

    private String lastName ;
    private String email ;
    private LocalDate dob ;
    private String address ;
    private String phone ;

    private DepartmentDTO departmentDTO ;

    private Set<Long> courseIds;
    private Set<CourseDTO> courseDTO ;



}
