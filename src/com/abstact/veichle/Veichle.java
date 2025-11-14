package com.abstact.veichle;

public abstract class Veichle {

    private String model;

    Veichle(String model){
        this.model=model;

    }

    public abstract void start();

    public void fuelType(){
        System.out.println("Fuel can be petrol/diesel");
    }
}
