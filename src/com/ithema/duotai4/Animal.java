package com.ithema.duotai4;

public abstract class Animal {
    //颜色和年龄
    private String color;
    private int age;
    //构造方法
    public Animal() {
    }

    public Animal(String color, int age) {
        this.color = color;
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract void eat(String something);
}
