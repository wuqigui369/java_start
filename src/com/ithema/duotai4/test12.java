package com.ithema.duotai4;

public class test12 {
    static void main() {
        Person person = new Person();
        person.keepPet(new Dog(), "骨头");
        //分割线
        System.out.println("-----------------");

        person.keepPet(new Cat(), "鱼");
    }
}
