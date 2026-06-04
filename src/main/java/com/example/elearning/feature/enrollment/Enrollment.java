package com.example.elearning.feature.enrollment;

import com.example.elearning.feature.course.Course;
import com.example.elearning.feature.student.Student;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Course course;

    private String paymentMethod;
    private Boolean paymentStatus;
    private LocalDateTime enrolledAt;
}
