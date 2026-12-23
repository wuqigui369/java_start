package com.ithema.work3;

public class Clothes extends Goods{
    private String size;
    private String color;

    public Clothes() {
    }

    public Clothes(String name, double price, String size, String color) {
        super(name, price);
        this.size = size;
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    @Override
    public void showInfo() {
        System.out.println("名称：" + getName() + ", 价格：" + this.getPrice() + ", 尺码：" + this.getSize() + ", 颜色：" + this.getColor());
    }
}
