package com.ithema.duotai2;

public class Car extends Vehicle{
    //品牌，行驶速度
    private String brand;
    private int speed;

    public Car() {
    }

    public Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public void move() {
        System.out.println(getBrand() + "品牌的车以" + getSpeed() + "km/h的速度在移动");
    }
    public void honk() {
        System.out.println("车的喇叭响了");
    }
}
