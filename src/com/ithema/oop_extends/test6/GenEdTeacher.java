package com.ithema.oop_extends.test6;

public class GenEdTeacher extends Teacher {
    public GenEdTeacher() {
    }

    public GenEdTeacher(String name, int age) {
        super(name, age);
    }

    //重写行为教书：
    @Override
    public void teach() {
        System.out.println(this.getName() + "交通识知识");
    }
}
