package com.example.CRUD.Controller;

import com.example.CRUD.Entity.Department;
import com.example.CRUD.Services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {


    private DepartmentService service ;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public Department create(@Valid @RequestBody Department dept){

        return service.save(dept);
    }

    @GetMapping
    public List<Department> getAll(){
        return service.findAll();

    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id){
        return service.findById(id).orElse(null);

    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id , @Valid @RequestBody Department dept){

        dept.setId(id);
        return service.save(dept);

    }

}
