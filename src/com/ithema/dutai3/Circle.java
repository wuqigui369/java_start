package com.ithema.dutai3;

public class Circle extends Figure {
    private double radius;
    //圆周率
    private static final double PI = 3.14;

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

    @Override
    public void perimterandarea() {
        System.out.println("圆的半径是：" + radius);
        System.out.println("圆的周长是：" + 2 * PI * radius);
        System.out.println("圆的面积是：" + PI * radius * radius);
    }

}
