package com.example.CRUD.Controller;

import com.example.CRUD.DTO.CourseDTO;
import com.example.CRUD.Services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/Courses")
public class CourseController {

    public final CourseService courseService ;


    @GetMapping
    public Set<CourseDTO> getAllCourse(){

       return courseService.getAllCourses();


    }

    @PostMapping
    public CourseDTO create(CourseDTO courseDTO){

      return courseService.createCourse(courseDTO);

    }

}
