package com.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Table(name = "batch")
@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BatchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer batchId;

    String batchName;

    @ManyToOne
    @JoinColumn(name = "facultyId")
    UserEntity users;

    @ManyToOne
    @JoinColumn(name = "subjectId")
    Subjectentity subjects;

    @Enumerated(EnumType.STRING)
    Status status;

    LocalDate startDate;
    LocalDate endDate;

    String description;
}

enum Status {
    NotStarted, OnGoing,Complated,Hold
}
