package com.ithema.work1;

public class Worker {
    private int ID;
    private String name;
    private double salary;

    public Worker() {
    }

    public Worker(int ID, String name, double salary) {
        this.ID = ID;
        this.name = name;
        this.salary = salary;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void work() {
        System.out.println(this.name+"员工正在工作。");
    }
    public void eat() {
        System.out.println(this.name+"员工正在吃大米饭。");
    }
    public void sleep() {
        System.out.println(this.name+"员工正在睡觉。");
    }
}
