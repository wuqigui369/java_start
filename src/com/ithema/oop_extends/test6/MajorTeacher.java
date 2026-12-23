package com.ithema.oop_extends.test6;

public class MajorTeacher extends Teacher {
    private String subject;
    public MajorTeacher() {
    }
    public MajorTeacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    //重写教书方法
    @Override
    public void teach() {
        System.out.println(this.getName() + "教" + this.subject);
    }
}
