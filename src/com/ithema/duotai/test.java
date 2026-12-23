package com.ithema.duotai;

public class test {
    static void main() {
        StudentManager sm1 = new StudentManager();

        Person t1 = new Student("张三", "123456", "123456");
        sm1.register(t1);
    }
}
