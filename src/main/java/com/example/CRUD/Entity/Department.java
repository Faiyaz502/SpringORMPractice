package com.example.CRUD.Entity;

import com.example.CRUD.Config.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Entity
@EqualsAndHashCode(callSuper = true,onlyExplicitlyIncluded = true)
@Table(
        name = "department",
        uniqueConstraints = {
                @UniqueConstraint(name = "UK_DEPARTMENT_NAME", columnNames = {"name"})
        }

)
public class Department extends BaseEntity {

    @NotBlank(message = "Department name is required")
    @Size(min = 2, max = 50)
    private String name;


    @OneToMany(mappedBy = "department",cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
    @JsonIgnoreProperties("department")
    private List<Student> students ;

}
