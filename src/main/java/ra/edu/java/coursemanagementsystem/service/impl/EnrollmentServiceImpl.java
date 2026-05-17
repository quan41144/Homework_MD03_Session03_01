package ra.edu.java.coursemanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.coursemanagementsystem.repository.EnrollmentRepo;
import ra.edu.java.coursemanagementsystem.service.EnrollmentService;
@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    private EnrollmentRepo enrollmentRepo;
    @Autowired
    public EnrollmentServiceImpl(EnrollmentRepo enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }
}
