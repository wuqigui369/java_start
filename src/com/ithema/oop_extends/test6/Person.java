package com.ithema.oop_extends.test6;

public class Person {
    private String name;
    private int age;

    public Person() {
    }
    public Person(String name, int age) {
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

    //行为：吃饭、睡觉
    public void eat() {
        System.out.println(this.name + "吃饭");
    }

    public void sleep() {
        System.out.println(this.name + "睡觉");
    }

}
