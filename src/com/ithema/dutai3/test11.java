package com.ithema.dutai3;

public class test11 {
    static void main() {
        Student s1 = new Student("张三", 18);
        Circle c1 = new Circle(2);
        s1.math(c1);
        System.out.println("--------------------");
        Rectangle r1 = new Rectangle(2, 3);
        s1.math(r1);
    }
}
