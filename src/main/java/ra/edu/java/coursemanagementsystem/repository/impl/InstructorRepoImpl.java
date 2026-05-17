package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.Instructor;
import ra.edu.java.coursemanagementsystem.repository.InstructorRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepoImpl implements InstructorRepo {
    List<Instructor> instructors = new ArrayList<>();
    public InstructorRepoImpl() {
        instructors.add(new Instructor(1, "Nguyen Van A", "a.nguyen@email.com"));
        instructors.add(new Instructor(2, "Tran Thi B", "b.tran@email.com"));
    }
}
