package net.javaguides.springmvc.helloworld.controller.student;

import lombok.RequiredArgsConstructor;
import net.javaguides.springmvc.helloworld.service.student.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping("/{id}")
    public String getStudent(@PathVariable("id") int id, Model m){
        m.addAttribute("student",studentService.getStudent(id));
        return "student";
    }
}
