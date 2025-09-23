package com.example.CRUD.Repository;

import com.example.CRUD.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface CourseRepo extends JpaRepository<Course,Long> {


}
