package com.ithema.duotai4;

public class Cat extends Animal {
    public Cat(String color, int age) {
        super(color, age);
    }
    public Cat() {
    }
    @Override
    public void eat(String something) {
        System.out.println("猫吃" + something);
    }
    public void catchMouse() {
        System.out.println("猫抓老鼠");
    }
}
