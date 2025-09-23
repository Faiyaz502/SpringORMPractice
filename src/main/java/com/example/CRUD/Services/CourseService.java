package com.example.CRUD.Services;

import com.example.CRUD.DTO.CourseDTO;
import com.example.CRUD.Entity.Course;
import com.example.CRUD.Entity.Student;
import com.example.CRUD.Repository.CourseRepo;
import com.example.CRUD.Repository.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseService {

    StudentRepo studentRepository;
    CourseRepo courseRepository ;


    public CourseService(StudentRepo st , CourseRepo ct){
        this.studentRepository = st ;
        this.courseRepository = ct ;
    }

    // Create Course
    @Transactional
    public CourseDTO createCourse(CourseDTO courseDTO) {
        Course course = new Course();
        course.setName(courseDTO.getName());

        if (courseDTO.getStudentIds() != null) {
            course.setStudents(new HashSet<>(studentRepository.findAllById(courseDTO.getStudentIds())));
        }

        Course saved = courseRepository.save(course);
        return mapToDTO(saved);
    }

    // Get All Courses
    public Set<CourseDTO> getAllCourses() {
        List<Course> courseList = courseRepository.findAll();


        return courseList
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toSet());
    }

    // Get Course by ID
    public CourseDTO getCourseById(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        return course.map(this::mapToDTO).orElse(null);
    }

    // Update Course
    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        course.setName(courseDTO.getName());

        if (courseDTO.getStudentIds() != null) {
            course.setStudents(new HashSet<>(studentRepository.findAllById(courseDTO.getStudentIds())));
        }

        return mapToDTO(courseRepository.save(course));
    }

    // Delete Course
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // Mapper: Entity -> DTO
    private CourseDTO mapToDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());

        if (course.getStudents() != null) {
            dto.setStudentIds(course.getStudents()
                    .stream()
                    .map(Student::getId)
                    .collect(Collectors.toSet()));
        }

        return dto;
    }


}


