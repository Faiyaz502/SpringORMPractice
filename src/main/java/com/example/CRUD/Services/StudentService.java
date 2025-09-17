package com.example.CRUD.Services;

import com.example.CRUD.Entity.Department;
import com.example.CRUD.Entity.Student;
import com.example.CRUD.Repository.DepartmentRepo;
import com.example.CRUD.Repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class StudentService {

    private final StudentRepo repository ;

    public StudentService(StudentRepo repository){
        this.repository = repository ;
    }

    public Student save(Student dept){

        return repository.save(dept);
    }

    public List<Student> findAll(){
        return repository.findAll();

    }

    public Optional<Student> findById(Long id){

        return repository.findById(id);
    }

    public void deletedById(Long id){

        repository.deleteById(id);
    }
}
