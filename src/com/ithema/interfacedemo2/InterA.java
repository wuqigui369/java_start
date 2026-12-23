package com.ithema.interfacedemo2;

public interface InterA {
    public default void login(){
        System.out.println("尝试登录");
        method();
        System.out.println("登录成功");
    }

    public default void show(){
        System.out.println("尝试显示信息");
        method();
        System.out.println("显示信息");
    }
    private void method(){
        System.out.println("检查用户名和密码");
    }
}
