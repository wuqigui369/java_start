package com.ithema.duotai2;

public class test {
    public static void main(String[] args) {
        Person p1 = new Person("张三", 18, "男");
        p1.printInfo();
        Vehicle b1 = new Bicycle("凤凰", 15);
        p1.drive(b1);

        Vehicle c1 = new Car("宝马", 120);
        p1.drive(c1);

    }
}
