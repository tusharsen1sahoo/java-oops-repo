package com.backAccount.operations;
import java.util.*;

public class Banking {
    private int accountNumber;
    private double balance;

    //constructor
    Banking(int accountNumber, double amount) {
        this.accountNumber = accountNumber;
        this.balance = amount;
    }


    public void deposit(double amount) {
        this.balance = this.balance + amount;
        System.out.println("Amount deposited= " + this.balance);
    }

    public void withdral(double amount) {
        if (amount <= this.balance) {
            this.balance = this.balance - amount;
            System.out.println("Amount withdral successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance(int accountNo) {
        if (this.accountNumber == accountNo) {
            return balance;
        } else
            System.out.println("Invalid account no");
        return 0;
    }


    public static void main(String[] args) {
        int accountNo;
        double balance;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your account no and balance");
        accountNo = sc.nextInt();
        balance = sc.nextDouble();
        Banking b1 = new Banking(accountNo, balance);

        while (true) {
            int option;
            System.out.println("Choose your operation");
            System.out.println("1.Withdral");
            System.out.println("2.Deposit");
            System.out.println("3.Get balance");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter amount");
                    double amount = sc.nextDouble();
                    b1.withdral(amount);
                    break;

                case 2:
                    System.out.println("Enter amount");
                    double bal = sc.nextDouble();
                    b1.deposit(bal);
                    break;
                case 3:
                    System.out.println("Enter AccountNo");
                    int acc = sc.nextInt();
                    System.out.println("Balance is:" + b1.getBalance(acc));
                    break;

                case 4:
                    System.out.println("👋 Thank you for banking with us!");
                    System.exit(0);
                    break;


                default:
                    System.out.println("choose a valid option");
            }
        }
    }
}