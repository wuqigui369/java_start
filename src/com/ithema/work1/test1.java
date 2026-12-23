package com.ithema.work1;

public class test1 {
    static void main() {
        Worker w1 = new Worker(1, "雷军", 5000000);
        System.out.println("工号是"+w1.getID()+"的"+w1.getName()+"的工资是"+w1.getSalary()+"元。");
        w1.work();
        w1.eat();

        System.out.println("-------------------------------");
        Chef c1 = new Chef(2, "张三", 6000);
        System.out.println("工号是"+c1.getID()+"的"+c1.getName()+"的工资是"+c1.getSalary()+"元。");
        c1.work();
        c1.eat();

        System.out.println("-------------------------------");
        manager m1 = new manager(3, "王五", 40000, 10000000);
        System.out.println("工号是"+m1.getID()+"的"+m1.getName()+"的工资是"+m1.getSalary()+"元。");
        m1.work();
        m1.eat();
    }
}
