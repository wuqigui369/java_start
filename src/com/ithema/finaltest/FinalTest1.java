package com.ithema.finaltest;

public class FinalTest1 {
    static void main() {
        Circle c = new Circle();
        c.setRadius(5);
        System.out.printf("The area of the circle is:%.2f%n ",c.getArea());
        System.out.printf("The perimeter of the circle is:%.2f%n " ,c.getPerimeter());

    }
}
