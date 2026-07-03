package com.StudentManagement.StudentProject.controller;

import com.StudentManagement.StudentProject.entity.StudentModel;
import com.StudentManagement.StudentProject.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/student")
    public StudentModel findById(@RequestParam int id){
        return service.findById(id);
    }

    @GetMapping("/students")
    public List<StudentModel> findAll(){
        return service.findAll();}

    @PostMapping("/save")
    public String save(@RequestBody StudentModel student){
        return service.save(student);
    }

    @PatchMapping("/update")
    public String update(@RequestParam int id, @RequestBody StudentModel student){
        return service.update(id,student);
    }

    @DeleteMapping("/delete")
    public String delete(@RequestParam int id, @RequestBody StudentModel student){
        return service.delete(id,student);
    }

    @GetMapping("/studentdetail")
    public StudentModel getValue(@RequestParam String name){ return service.getValue(name);}

    @GetMapping("/highscore")
    public StudentModel getHighScore(){
        return service.getHighScore();
    }

}
