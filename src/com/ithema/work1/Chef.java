package com.ithema.work1;

public class Chef extends Worker{
    public Chef() {
    }
    public Chef(int ID, String name, double salary) {
        super(ID, name, salary);
    }
    @Override
    public void work() {
        System.out.println(this.getName()+"厨师的工作是炒菜。");
    }
}
