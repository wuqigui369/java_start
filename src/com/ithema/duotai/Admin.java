package com.ithema.duotai;

public class Admin extends Person{
    public Admin() {
    }

    public Admin(String name, String account, String password) {
        super(name, account, password);
    }
    @Override
    public void work() {
        System.out.println("管理员的工作是管理网站！！");
    }
}
