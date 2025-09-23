package com.example.CRUD.Services;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import com.example.CRUD.DTO.CourseDTO;
import com.example.CRUD.DTO.DepartmentDTO;
import com.example.CRUD.DTO.StudentDTO;
import com.example.CRUD.Entity.Course;
import com.example.CRUD.Entity.Department;
import com.example.CRUD.Entity.Student;
import com.example.CRUD.Repository.CourseRepo;
import com.example.CRUD.Repository.DepartmentRepo;
import com.example.CRUD.Repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service

public class StudentService {

    private final StudentRepo repository ;

    private final CourseRepo courseRepository ;

    private final DepartmentRepo deptRepository;

    private final CourseService courseService ;

    public StudentService(StudentRepo repository,CourseRepo courseRepo ,DepartmentRepo deptRepository , CourseService cr){
        this.repository = repository ;
        this.courseRepository = courseRepo;
        this.deptRepository = deptRepository ;
        this.courseService = cr ;
    }
    @Transactional
    public StudentDTO save(StudentDTO studentDto){
          Student student = toEntity(studentDto);

        return toDTO(repository.save(student)) ;
    }

    public List<Student> findAll(){
        return repository.findAll();

    }

    public Optional<Student> findById(Long id){

        return repository.findById(id);
    }


    public StudentDTO getStudentById(Long id){

     return repository.findById(id).map(this::toDTO).orElseThrow(() -> new RuntimeException("Student Not FOund id"+id));


    }

    public void deletedById(Long id){
        if(!repository.existsById(id)){
            throw  new RuntimeException("Student Not found by ID"+id);
        }
        repository.deleteById(id);
    }



    public Set<StudentDTO> getAllStudent(){
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toSet());

    }

    public StudentDTO toDTO(Student student){

        if(student == null) return null ;

        StudentDTO stds = new StudentDTO();

        stds.setId(student.getId());
        stds.setFirstName(student.getFirstName());
        stds.setLastName(student.getLastName());
        stds.setEmail(student.getEmail());
        stds.setDob(student.getDob());
        stds.setPhone(student.getPhone());
        stds.setAddress(student.getAddress());

        if(student.getDepartment() != null){
            DepartmentDTO dt = new DepartmentDTO();

            dt.setId(student.getDepartment().getId());
            dt.setName(student.getDepartment().getName());

            stds.setDepartmentDTO(dt);

        }


        if(student.getCourses() != null){

            Set<Long> ids = student.getCourses().stream().map(Course::getId).collect(Collectors.toSet());
            stds.setCourseIds(ids);





        }





    return stds ;



    }


    public Student toEntity(StudentDTO dto){

        Student stds = new Student();

        stds.setId(dto.getId());
        stds.setFirstName(dto.getFirstName());
        stds.setLastName(dto.getLastName());
        stds.setEmail(dto.getEmail());
        stds.setDob(dto.getDob());
        stds.setPhone(dto.getPhone());
        stds.setAddress(dto.getAddress());

        if(dto.getDepartmentDTO() != null ){

          Department dt =  deptRepository.findById(dto.getDepartmentDTO().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));


            stds.setDepartment(dt);

        }

        if(dto.getCourseIds() != null){

            Set<Course> courses = new HashSet<>(courseRepository.findAllById(dto.getCourseIds()));

            stds.setCourses(courses);
        }

        return stds;


    }



}
