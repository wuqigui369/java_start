package com.ithema.oop_extends.test3;

public class Student extends Person {
    String grade;
    public Student() {
        //在子类中能用this(参数)调用子类自身的有参构造方法，但不能全部构造方法中都用。
        //必需要有一个有参构造方法，第一行必须写super(参数)调用父类的有参构造方法。
        this("张三", 18, "高一");
        System.out.println("子类的Student的无参构造方法运行了");
    }
    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
        System.out.println("子类的Student的有参构造方法运行了");
    }
    @Override
    public void eat() {
        super.eat();
        System.out.println("学生吃东西");
    }
}
