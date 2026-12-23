package com.ithema.oop_extends.test6;

public class Teacher extends Person {
    public Teacher() {
    }
    public Teacher(String name, int age) {
        super(name, age);
    }

    //行为：教书
    public void teach() {
        System.out.println(this.getName() + "教书");
    }
}
