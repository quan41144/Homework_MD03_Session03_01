package ra.edu.java.coursemanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.coursemanagementsystem.repository.CourseRepo;
import ra.edu.java.coursemanagementsystem.service.CourseService;
@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepo courseRepo;
    @Autowired
    public CourseServiceImpl(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }
}
