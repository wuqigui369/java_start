package com.ithema.interfacedemo1;

public class PingpangSporter extends Sporter implements English {
    public PingpangSporter() {
    }

    public PingpangSporter(String name, int age) {
        super(name, age);
    }

    @Override
    public void speak() {
        System.out.println("乒乓球运动员" + getName() + "在说英语");
    }

    @Override
    public void study() {
        System.out.println("乒乓球运动员" + getName() + "在学习");
    }
}
