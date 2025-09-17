package com.example.CRUD.Services;

import ch.qos.logback.core.pattern.parser.OptionTokenizer;
import com.example.CRUD.Entity.Department;
import com.example.CRUD.Repository.DepartmentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepo repository ;

    public DepartmentService(DepartmentRepo repository){
        this.repository = repository ;
    }
    public Department save(Department dept){

        return repository.save(dept);
    }

    public List<Department> findAll(){
        return repository.findAll();

    }

    public Optional<Department> findById(Long id){

       return repository.findById(id);
    }

    public void deletedById(Long id){

        repository.deleteById(id);
    }

}
