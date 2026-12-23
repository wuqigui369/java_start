package com.ithema.oop_extends.test1;

public class Test {
    static void main() {
        Student s1 = new Student();
        s1.name = "张三";
        s1.age = 18;
        s1.grade = "高三";
        System.out.println(s1.name + ", " + s1.age + ", " + s1.grade);
        s1.study();
        s1.eat();

        Teacher t1 = new Teacher();
        t1.name = "阿为";
        t1.age = 30;
        t1.subject = "数学";
        System.out.println(t1.name + ", " + t1.age + ", " + t1.subject);
        t1.teach();
        t1.eat();
    }
    }
