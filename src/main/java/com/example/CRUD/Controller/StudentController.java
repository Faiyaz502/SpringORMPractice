package com.example.CRUD.Controller;


import com.example.CRUD.DTO.StudentDTO;
import com.example.CRUD.Entity.Department;
import com.example.CRUD.Entity.Student;
import com.example.CRUD.Services.DepartmentService;
import com.example.CRUD.Services.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service ;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public StudentDTO create(@Valid @RequestBody StudentDTO st){

        return service.save(st);
    }

    @PostMapping("/test/{id}")
    public String Test(@Valid @RequestBody String st,@PathVariable Long id ){
        System.out.println(st);
        System.out.println(id);
        return  "" ;
    }

    @GetMapping
    public Set<StudentDTO> getAll(){

      return service.getAllStudent();

    }

    @GetMapping("/{id}")
    public StudentDTO getById(@PathVariable Long id){
        return service.getStudentById(id) ;

    }

    @PutMapping("/{id}")
    public StudentDTO update(@PathVariable Long id , @Valid @RequestBody StudentDTO st){

        st.setId(id);
        return service.save(st);

    }

    @GetMapping("/student/{id}")
    public StudentDTO getStudentById(@PathVariable Long id ){
        return service.getStudentById(id);
    }

    @GetMapping("/student/all")
    public Set<StudentDTO> getAllStudents(){
        return service.getAllStudent();
    }




}
