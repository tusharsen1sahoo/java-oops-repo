package com.shape.area;

public class Circle extends Shape {
  private double radious;

  public Circle(double radious){
      this.radious=radious;
  }

  @Override
    public void area(){

      double area=3.141*this.radious*this.radious;
      System.out.println("Area of circle is= "+area);
  }

}
