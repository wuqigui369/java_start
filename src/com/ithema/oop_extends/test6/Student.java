package com.ithema.oop_extends.test6;

public class Student extends Person {
    private String grade;
    public Student() {
    }

    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    //行为：学习
    public void study() {
        System.out.println(this.getName() + "学习");
    }
}
