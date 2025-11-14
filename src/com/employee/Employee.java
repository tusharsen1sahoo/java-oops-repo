package com.employee;
import java.util.*;
public class Employee {

    protected String name;
    protected double salary;

    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }

    public void showDetails(){

        System.out.println("Employee name :"+name);
        System.out.println("Employee salary:"+salary);
    }
}

