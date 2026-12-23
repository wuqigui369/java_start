package com.ithema.oop_extends.test3;

public class test {
    static void main() {
        //了解继承中成员的特点之一的继承中构造方法的特点
        //现在有两个JavaBean类：student：属性 name age grade
        //teacher：属性 name age subject
        //以及他们的父类：person：属性 name age
        //要求：创建一个person类，然后创建student类和teacher类，要求student类继承person类，teacher类继承person类，
        //每个类都带有无参构造方法和有参构造方法，以及带参数的构造方法。

        //结果会显示父类的无参构造方法运行了，因为默认有一个super()方法，调用父类的无参构造方法这是jvm的规定
        Student s1 = new Student();
        System.out.println(s1.name+", "+s1.age+", "+s1.grade);

        System.out.println("-------------------------------------------------");

        //如果我们要在子类中调用父类的有参构造，必须自己写super()方法，并且放在子类构造方法的第一行
        Teacher t1 = new Teacher("张雪峰", 30, "Java");
        System.out.println(t1.name+", "+t1.age+", "+t1.subject);

        //重写父类方法，也可以在重写的父类方法中用super关键字调用父类的方法
        t1.eat();
        s1.eat();

    }
}
