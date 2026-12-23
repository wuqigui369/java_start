package com.ithema.work2;

public class Employee {
    final static String COMPANY_NAME = "南通通富通科";
    private int id;
    private String name;
    private String job;
    //部门
    private String department;


    public Employee() {
    }



    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.department = "未分配";
    }
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.job = "未定岗位";
    }

    public Employee(int id, String name,String department ,String job) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.job = job;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void work() {
        System.out.println(this.name+"员工在"+COMPANY_NAME+"公司的"+this.department+"部门，负责"+this.job+"工作。");
    }
}
