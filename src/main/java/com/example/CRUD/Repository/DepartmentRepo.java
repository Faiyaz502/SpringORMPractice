package com.example.CRUD.Repository;

import com.example.CRUD.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepo extends JpaRepository<Department,Long> {


    Optional<Department> findByName(String name);
}
