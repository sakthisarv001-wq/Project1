package com.StudentManagement.StudentProject.service;

import com.StudentManagement.StudentProject.entity.StudentModel;
import com.StudentManagement.StudentProject.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class ServiceHere implements StudentService{

    @Autowired
    StudentRepository repository;

    @Override
    public StudentModel findById(int id) {
        return repository.findById(id).get();
    }

    @Override
    public List<StudentModel> findAll() {
        return repository.findAll();
    }

    @Override
    public String save(StudentModel model) {
        if(repository.save(model) != null){
            return "Saved";
        }
        return "Try again";    }


    @Override
    public String delete(int id, StudentModel model) {
        try {
            StudentModel student = repository.findById(id).orElseThrow(() -> new RuntimeException("ID NOT FOUND"));
            repository.delete(student);
            return "deleted";
        }catch(RuntimeException e){
            System.out.println(e);
        }
        return "THIS ID "+ id +" NOT FOUND" ;
    }

    @Override
    public String update(int id, StudentModel student){
        StudentModel model = repository.findById(id).get();
        model.setName(student.getName());
        model.setTotalmarks(student.getTotalmarks());
        if(repository.save(model) != null){
            return "Updated";
        }
        return "Try again";
    }


    @Override
    public StudentModel getValue(String name){
        return repository.getValue(name);
    }

    @Override
    public StudentModel getHighScore(){
        return repository.getHighestScore();
    }

}
