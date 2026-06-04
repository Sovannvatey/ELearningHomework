package com.example.elearning.feature.instructor;

import com.example.elearning.feature.course.Course;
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
@Table(name = "instructor_profiles")
public class Instructor {
    @Id
    private String userId;

    private String bio;
    private String jobTitle;
    private String phoneNumber;
    private String githubLink;
    private String fbLink;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;
}
