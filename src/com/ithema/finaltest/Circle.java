package com.ithema.finaltest;


public class Circle {
    private double radius;
    private final double PI = 3.14;

    public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getPI() {
        return PI;
    }
    //行为
    //1.计算圆的面积：
    public double getArea() {
        return PI * radius * radius;
    }
    //计算圆的周长
    public double getPerimeter() {
        return 2 * PI * radius;
    }
}
