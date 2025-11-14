package com.shape.area;

public class Main {
    public static void main(String[]args){
        Shape[]shapes=new Shape[3];
        shapes[0]=new Circle(7);
        shapes [1]=new Rectangle(8,9);
        shapes [2]=new Circle(10);

        for(Shape sf: shapes){
            sf.area();
        }

    }
}
