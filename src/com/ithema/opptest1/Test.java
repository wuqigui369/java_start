package com.ithema.opptest1;

public class Test {
    static void main() {
        //无参构造方法
        Student stu1 = new Student();
        stu1.setName("张三");
        stu1.setAge(18);
        System.out.println(stu1.getName());
        System.out.println(stu1.getAge());
        stu1.study();
        stu1.eat();
        stu1.sleep();
        System.out.println("******************");

        //有参构造方法
        Student stu2 = new Student("老茧麻子", 62);
        System.out.println(stu2.getName());
        System.out.println(stu2.getAge());
        stu2.study();
        stu2.eat();
        stu2.sleep();
        System.out.println("******************");


        Teacher tea1 = new Teacher();
        tea1.setName("张老师");
        tea1.setAge(35);
        tea1.setSubject("Java");
        System.out.println(tea1.getName());
        System.out.println(tea1.getAge());
        System.out.println(tea1.getSubject());
        tea1.teach();


        System.out.println("******************");

        Teacher tea2 = new Teacher("刘备老师", 55, "三国杀");
        System.out.println(tea2.getName());
        System.out.println(tea2.getAge());
        System.out.println(tea2.getSubject());
        tea2.teach();

        System.out.println("******************");

        stu1.attendClass(tea1);
        stu1.attendClass(tea2);
        stu2.attendClass(tea1);
        stu2.attendClass(tea2);
    }
}
