package com.cal.calculatorusingc;
import java.util.*;
public class calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers");
        double num1=sc.nextInt();
        double num2= sc.nextInt();

        System.out.println("Choose your operation from below");
        System.out.println("1.Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        int operation=sc.nextInt();
        double result;

        switch (operation){
            case 1: result=num1+num2;
                    System.out.println("Result= "+result);
                    break;
            case 2:
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case 4:
                if (num2!=0){
                    result=num1/num2;
                    System.out.println("Resul:"+ result);
                    break;
                }
                else {
                    System.out.println("Division is not possible by 0");
                    break;
                }
            default:
                System.out.println("Enter a valid no");
        }
        sc.close();
    }
}
