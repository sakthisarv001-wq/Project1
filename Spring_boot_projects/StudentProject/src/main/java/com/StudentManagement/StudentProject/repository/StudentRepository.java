package com.StudentManagement.StudentProject.repository;

import com.StudentManagement.StudentProject.entity.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentModel, Integer> {

    // query annotation

    @Query("select s from StudentModel s where name = :name")
    StudentModel getValue(String name);

  // @Query(name = "StudentModel.getHighestScore", nativeQuery = true)
   StudentModel getHighestScore();



}
