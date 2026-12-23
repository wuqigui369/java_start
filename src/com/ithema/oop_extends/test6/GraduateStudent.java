package com.ithema.oop_extends.test6;

public class GraduateStudent extends Student {
    public GraduateStudent() {
    }

    public GraduateStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    //重写：学习方法
    @Override
    public void study() {
        System.out.println(this.getName() + "正在攻读硕士学位");
    }

    //重写睡觉方法
    @Override
    public void sleep() {
        System.out.println(this.getName() + "硕士研究生住宿条件升级，可以在豪华宿舍睡大觉！！！");
    }
}
