package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.Course;
import ra.edu.java.coursemanagementsystem.repository.CourseRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepoImpl implements CourseRepo {
    List<Course> courses = new ArrayList<>();
    public CourseRepoImpl() {
        courses.add(new Course(101, "Java BootCamp", "Active", 1));
        courses.add(new Course(102, "Web Development", "Pending", 1));
        courses.add(new Course(103, "Database Design", "Active", 2));
    }
}
