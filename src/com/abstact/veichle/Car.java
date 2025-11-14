package com.abstact.veichle;

public class Car extends Veichle implements Electric{
   private boolean isElectric;

    Car(String model,boolean isElectric){
        super(model);
        this.isElectric=isElectric;
    }

    @Override
    public void start() {
        if (isElectric) {
            System.out.println("Veichle is starting silently");
        } else {
            System.out.println("Veichle is starting with a ignition");
        }
    }


    @Override
    public void chargeBattery(){
        if(isElectric){
            System.out.println("Battery is charging");
        }
        else{
            System.out.println("This is not a electic veichle");
        }
    }

    @Override
    public void fuelType(){
        if(isElectric){
            System.out.println("Its run on battery");
        }
        else
            System.out.println("Its run on diesel/petrol");
    }
}
