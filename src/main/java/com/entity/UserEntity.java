package com.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "FacultyDetails")
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    private String firstName;
    private String lastName;
    private Role role;  
    
    private String email;
    private String password;
    private boolean active;  
    private Gender gender;  
    private String profilePic;


    public enum Role {
        FACULTY, ADMIN
    }

    public enum Gender {
        MALE, FEMALE, OTHER
    }
}
