package com.ithema.interfacedemo1;

public class BasketballCoach extends Coach{
    public BasketballCoach() {
    }

    public BasketballCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void train() {
        System.out.println("篮球教练"+getName()+"在教篮球");
    }
}
