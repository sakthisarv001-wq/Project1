package com.Student_Course_Management_System.SCMS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentServices service;

    @GetMapping("/view")
    public ArrayList<StudentModel> viewCouseDetails (){
        return service.st;
    }

    @DeleteMapping("/delete")
    public String removeCourse (@RequestBody StudentModel student){
        if(service.removeStudent(student.getStudentId())){
            return "Deteted";
        }
        return "Id Not Found";
    }

    @PatchMapping("/reset")
    public String updateCourse (@RequestBody StudentModel student){
        if(service.updateStudent(student.getStudentName(), student.getStudentId(), student.getCourse())){
            return "Updated";
        }
        return "Id Not Found";
    }

    @PostMapping("/save")
    public String addStudent (@RequestBody StudentModel student){
     service.addStudent(student.getStudentName(), student.getStudentId(), student.getCourse());
        return "Saved";
    }

}
