package com.ithema.dutai3;

public class Rectangle extends Figure {
    private double length;
    private double width;

    public Rectangle() {
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public void perimterandarea() {
        System.out.println("矩形的长度是：" + length);
        System.out.println("矩形的宽度是：" + width);
        System.out.println("矩形的周长是：" + 2 * (length + width));
        System.out.println("矩形的面积是：" + length * width);
    }

}

