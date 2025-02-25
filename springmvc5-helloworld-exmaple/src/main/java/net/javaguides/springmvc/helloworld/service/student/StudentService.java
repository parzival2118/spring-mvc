package net.javaguides.springmvc.helloworld.service.student;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import net.javaguides.springmvc.helloworld.base.dao.SuperRepo;
import net.javaguides.springmvc.helloworld.base.service.SuperService;
import net.javaguides.springmvc.helloworld.dao.student.StudentRepo;
import net.javaguides.springmvc.helloworld.model.student.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService extends SuperService<Student,Integer> {

    private StudentRepo studentRepo;
    public Student getStudent(int id){
        return getEntity(id);
    }
    @Autowired
    public StudentService(SuperRepo<Student, Integer> superRepo, StudentRepo studentRepo) {
        super(superRepo);
        this.studentRepo = studentRepo;
    }
}
