package com.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Table(name = "Batch_Student")
@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BatchStudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer batchStudentId;

    @ManyToOne
    @JoinColumn(name = "batchId")
    private BatchEntity batch;

    @ManyToOne
    @JoinColumn(name = "studentId")
    private StudentEntity student;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        ENROLL, LEFT, COMPLETED, REVISION, NA
    }
}
