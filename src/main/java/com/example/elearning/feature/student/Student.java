package com.example.elearning.feature.student;

import com.example.elearning.feature.enrollment.Enrollment;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "student_profiles")
public class Student {
    @Id
    private String userId;

    private String university;
    private String major;
    private String bio;
    private String phoneNumber;
    private String githubLink;
    private String fbLink;

    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollment;
}
