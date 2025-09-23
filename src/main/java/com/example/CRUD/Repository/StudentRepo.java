package com.example.CRUD.Repository;

import com.example.CRUD.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student,Long> {

    // ✅ Fetch students with their courses and department in one query
    @Query("SELECT DISTINCT s FROM Student s " +
            "LEFT JOIN FETCH s.courses " +
            "LEFT JOIN FETCH s.department")
    List<Student> findAllWithRelations();


}
