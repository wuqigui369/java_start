package com.ithema.work3;

public class Goods {
    private String name;
    private double price;

    public Goods() {
    }
    public Goods(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //行为showinfo
    public void showInfo() {
        System.out.println("名称：" + this.getName() + ", 价格：" + this.getPrice());
    }

}
