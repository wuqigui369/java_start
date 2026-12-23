package com.ithema.opptest1;

public class Student {
    private String name;
    private int age;
    //无参构造方法
    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    //行为：学习，吃饭，睡觉
    public void study() {
        System.out.println(name+"正在学习");
    }
    public void eat() {
        System.out.println(name+"正在吃饭");
    }
    public void sleep() {
        System.out.println(name+"正在睡觉");
    }
    public void attendClass(Teacher teacher){
        System.out.println(name+"正在上"+teacher.getName()+"的"+teacher.getSubject()+"课");
    }
}
