package com.ithema.work3;

public class Electronics extends Goods{
    //品牌
    private String brand;
    //型号
    private String model;

    public Electronics() {
    }

    public Electronics(String name, double price, String brand, String model) {
        super(name, price);
        this.brand = brand;
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    //重写showInfo方法，打印名称、价格、品牌、型号
    @Override
    public void showInfo() {
        System.out.println("名称：" + getName() + ", 价格：" + this.getPrice() + ", 品牌：" + this.getBrand() + ", 型号：" + this.getModel());
    }
}
