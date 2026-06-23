package com.Project.Execute.Calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public int calci(int num1, int num2, String todo){
        int value = 0;
        switch(todo){
            case "sum":
                value = num1+num2;
                break;

            case "sub":
                value = num1-num2;
                break;

            case "div":
                value = num1%num2;
                break;

            case "mul":
                value = num1*num2;
                break;
        }
    return value;
    }

}
