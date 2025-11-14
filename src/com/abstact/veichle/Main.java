package com.abstact.veichle;

public class Main {
    public static void main(String[] args){
        Car[]v=new Car[3];
        v[0]=new Car("m1",true);
        v[1]=new Car("m2",false);
        v[2]=new Car("m3",false);

        for(Car vi:v){
            vi.start();
            vi.fuelType();
            vi.chargeBattery();

        }
    }
}
