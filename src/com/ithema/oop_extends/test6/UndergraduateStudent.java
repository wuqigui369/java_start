package com.ithema.oop_extends.test6;

public class UndergraduateStudent extends Student { ;
    public UndergraduateStudent() {
    }
    public UndergraduateStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    //重写：学习方法
    @Override
    public void study() {
        System.out.println(this.getName() + "正在攻读学士学位");
    }

}
