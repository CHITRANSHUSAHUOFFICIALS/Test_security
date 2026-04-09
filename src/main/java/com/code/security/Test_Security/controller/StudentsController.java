package com.code.security.Test_Security.controller;

import com.code.security.Test_Security.entity.Students;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentsController {

    private List<Students> students = new ArrayList<>(List.of(
            new Students(1L,"Student 1",59),
            new Students(2L,"Student 2",50)
    ));

    @GetMapping
    public List<Students> getStudents(){
        return  students;
    }

    @PostMapping
    public Students save(@RequestBody Students student){
        students.add(student);
        return student;
    }

}
