package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.Enrollment;
import ra.edu.java.coursemanagementsystem.repository.EnrollmentRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepoImpl implements EnrollmentRepo {
    List<Enrollment> enrollments = new ArrayList<>();
    public EnrollmentRepoImpl() {
        enrollments.add(new Enrollment(1001, "Nguyen Duc Hong Quan", 101));
        enrollments.add(new Enrollment(1002, "Le Van C", 103));
    }
}
