package com.ithema.oop_extends.test3;

public class Person {
    String name;
    int age;

    public Person() {
        System.out.println("父类Person的无参构造方法运行了");
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("父类Person的有参构造方法运行了");
    }

    public void eat() {
        System.out.println("人吃东西");
    }
}
