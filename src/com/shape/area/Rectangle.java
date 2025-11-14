package com.shape.area;

public class Rectangle extends Shape {
   private double length,bredth;
 public Rectangle(double length,double bredth) {
     this.length=length;
     this.bredth=bredth;
 }
   @Override
   public void area() {
     double area=this.length*this.bredth;
       System.out.println("Area of rectangle is= "+area);
   }
}











































































