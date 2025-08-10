package com.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "StudentDetails")
@Data
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentId;

    private String firstName;
    private String middleName;
    private String lastName;

    private Gender gender;  

    private LocalDate birthDate;  
    private String contactNum;
    private String motherName;
    private String fatherName;
    private String motherContactN;
    private String fatherContactNum;
    
    private String email;
    private String password;
    private String profilePic;
    
    private LocalDate enrollmentDate;  
    private BatchType batchType;  

 
}

enum Gender {
    MALE, FEMALE, OTHER
}

enum BatchType {
   ONE_TO_ONE,GENERAL_40,GENERAL_200,CLUB
   
}

