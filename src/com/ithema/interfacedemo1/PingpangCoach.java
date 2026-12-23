package com.ithema.interfacedemo1;

public class PingpangCoach extends Coach implements English{
    public PingpangCoach() {
    }

    public PingpangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void train() {
        System.out.println("乒乓球教练"+getName()+"在教乒乓球");
    }

    @Override
    public void speak() {
        System.out.println("乒乓球教练"+getName()+"在说英语");
    }
}
