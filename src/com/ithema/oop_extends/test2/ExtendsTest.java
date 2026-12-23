package com.ithema.oop_extends.test2;

public class ExtendsTest {
    public static void main(String[] args) {
        zi z = new zi();
        z.show();
    }
}
class Fu{
    String name = "父类名称";
    public void show2(){
        System.out.println("父类方法");
    }
}

class zi extends Fu{
    String name = "子类名称";
    void show(){
        String name = "方法中的名称";
        System.out.println(name);
        System.out.println(this.name);
        System.out.println(super.name);
    }

}