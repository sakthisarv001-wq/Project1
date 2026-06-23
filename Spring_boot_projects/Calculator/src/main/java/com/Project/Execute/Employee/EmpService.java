package com.Project.Execute.Employee;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpService {

    static  ArrayList<EmpModel> emp = new ArrayList<>(List.of(
            new EmpModel(101,"sasi"),
            new EmpModel(102,"goms"),
            new EmpModel(103,"raju"),
            new EmpModel(104,"sakthi")));

    public ArrayList<EmpModel> display(int value){

        ArrayList<EmpModel> em = new ArrayList<>();

        for(int i=0; i<emp.size(); i++){
            EmpModel e = emp.get(i);
            if(value == e.getId()){
                em.add(new EmpModel(e.getId(),e.getName()));
            }
        }
        return em;
    }

}
