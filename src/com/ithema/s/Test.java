package com.ithema.s;

public class Test {
    static void main() {
        Student s1 = new Student();
        s1.name = "小实施";
        s1.age = 19;
        Student.teacher = "张老师";

        Student s2 = new Student();
        s2.name = "小蛋蛋";
        s2.age = 20;

        System.out.println(s1.name + "," + s1.age + "," + s1.teacher);
        System.out.println(s2.name + "," + s2.age + "," + s2.teacher);
    }
}
