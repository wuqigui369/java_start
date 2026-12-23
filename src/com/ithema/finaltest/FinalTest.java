package com.ithema.finaltest;

public class FinalTest {
    static void main() {
        final String MY_NAME = "ZhangSan";
        System.out.print(MY_NAME);
        // MY_NAME = "Lisi"; // Error: Cannot assign a value to final variable 'MY_NAME'
        //final修饰引用类型变量，表示引用不能指向其他对象，但对象的属性可以修改
        final Student student = new Student("ZhangSan", 18);
        System.out.println(student.getName() + " " + student.getAge());
        student.setAge(11);
        student.setName("oo");
        System.out.print(student.getName() + " " + student.getAge());
    }
}
