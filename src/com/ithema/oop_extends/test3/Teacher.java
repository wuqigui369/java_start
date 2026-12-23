package com.ithema.oop_extends.test3;

public class Teacher extends Person {
    String subject;
    public Teacher() {
        System.out.println("Teacher的无参构造方法运行了");
    }
    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
        System.out.println("Teacher的有参构造方法运行了");
    }
    @Override
    public void eat() {
        System.out.println("老师吃东西");
    }
}
