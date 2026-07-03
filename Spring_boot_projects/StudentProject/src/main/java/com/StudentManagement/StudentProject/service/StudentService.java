package com.StudentManagement.StudentProject.service;

import com.StudentManagement.StudentProject.entity.StudentModel;

import java.util.List;


public interface StudentService {

    public StudentModel findById(int id);
    public List<StudentModel> findAll();
    public String save(StudentModel model);
    public String delete(int id, StudentModel model);
    public String update(int id, StudentModel student);
    public StudentModel getValue(String name);
    public StudentModel getHighScore();

}
