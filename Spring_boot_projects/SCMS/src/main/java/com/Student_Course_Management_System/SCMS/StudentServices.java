package com.Student_Course_Management_System.SCMS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServices {

    ArrayList<StudentModel> st = new ArrayList<>(
            List.of(
                    new StudentModel(
                            "sakthi",
                            101,
                            new ArrayList<>(List.of("java", "html"))
                    )
            )
    );

    public boolean addStudent(String name, int id, ArrayList<String> course){
        st.add(new StudentModel(name,id,course));
        return true;
    }

    public boolean updateStudent(String name, int id, ArrayList<String> course){
        for(int i=0; i<st.size(); i++){
            StudentModel s = st.get(i);
            if(s.getStudentId() == id){
                s.setStudentName(name);
                s.setStudentId(id);
                s.setCourse(course);
                return true;
            }
        }
        return false;
    }

    public boolean removeStudent(int id){
        for(int i=0; i<st.size(); i++){
            StudentModel s = st.get(i);
            if(s.getStudentId() == id){
                st.remove(i);
                return true;
            }
        }
        return false;
    }

}

