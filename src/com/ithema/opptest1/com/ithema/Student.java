package com.ithema.opptest1.com.ithema;

public class Student {
    String name;
    int age;
    public Student() {
    }
    //全参构造器

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void study() {
        int age = 18;
        System.out.println( age + ",学生正在学习");
        System.out.println(this.age + ",学生正在学习");
    }
}
