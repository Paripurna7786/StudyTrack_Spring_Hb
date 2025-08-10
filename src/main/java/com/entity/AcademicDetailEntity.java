package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "AcademicDetails")
public class AcademicDetailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int academicId; 

    @OneToOne
    @JoinColumn(name = "studentId", referencedColumnName = "studentId", nullable = false)
    private StudentEntity student;

    private String instituteName;
    private String courseStream;
    private String semester;

}
