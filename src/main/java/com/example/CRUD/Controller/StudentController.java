package com.example.CRUD.Controller;


import com.example.CRUD.Entity.Department;
import com.example.CRUD.Entity.Student;
import com.example.CRUD.Services.DepartmentService;
import com.example.CRUD.Services.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service ;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student create(@Valid @RequestBody Student st){

        return service.save(st);
    }

    @PostMapping("/test/{id}")
    public String Test(@Valid @RequestBody String st,@PathVariable Long id ){
        System.out.println(st);
        System.out.println(id);
        return  "" ;
    }

    @GetMapping
    public List<Student> getAll(){
        return service.findAll();

    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id){
        return service.findById(id).orElse(null);

    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id , @Valid @RequestBody Student st){

        st.setId(id);
        return service.save(st);

    }




}
