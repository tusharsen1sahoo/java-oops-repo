package com.employee;

public class Manager extends Employee{
    double bonous;

    Manager(String name, double salary,double bonous){
       super(name,salary);
        this.bonous=bonous;
    }

    @Override
    public void showDetails(){
        System.out.println("Employee name :"+name);
        System.out.println("Employee salary:"+salary);
        System.out.println("Employee bonous:"+bonous);
    }

    public static void main(String[] args){
        Manager m1=new Manager("John",1000,200);
        m1.showDetails();

        Employee e1=new Employee("Harris",800);

        e1.showDetails();
    }
}
