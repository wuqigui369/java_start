package com.ithema.duotai;

public class StudentManager {
    public void register(Person person) {
        //注册功能
        System.out.println("姓名为"+person.getName()+"的用户注册成功了。"+"账号："+person.getAccount()+"，密码："+person.getPassword());
        person.work();
    }
}
