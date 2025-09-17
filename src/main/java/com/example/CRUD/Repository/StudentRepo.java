package com.example.CRUD.Repository;

import com.example.CRUD.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {




}
