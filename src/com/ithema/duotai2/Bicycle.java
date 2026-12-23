package com.ithema.duotai2;

public class Bicycle extends Vehicle {
//品牌，行速
    private String brand;
    private int speed;
    public Bicycle() {
    }
    public Bicycle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    //get和set方法
    public String getBrand() {
        return brand;
    }
    public int getSpeed() {
        return speed;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }



    @Override
    public void move() {
        System.out.println(getBrand() + "品牌的自行车在以" + getSpeed() + "km/h的速度在移动");
    }
    public void ringBell() {
        System.out.println("自行车的铃铛响了");
    }

}
