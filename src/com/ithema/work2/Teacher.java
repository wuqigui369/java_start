package com.ithema.work2;

public class Teacher extends Employee{
    public Teacher() {
    }

    public Teacher(int id, String name) {
        super(id, name);
    }

    public Teacher(int id, String name, String department) {
        super(id, name, department);
    }

    public Teacher(int id, String name,  String department, String job) {
        super(id, name, department, job);
    }

}
