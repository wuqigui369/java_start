package com.ithema.opptest1;

public class Teacher {
    private String name;
    private int age;
    private String subject;

    public Teacher() {
    }

    public Teacher(String name, int age, String subject) {
        this.name = name;
        this.age = age;
        this.subject = subject;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    //行为：老师交什么科目，fa
    public void teach() {
        System.out.println(name + "正在教" + subject);
    }
}
