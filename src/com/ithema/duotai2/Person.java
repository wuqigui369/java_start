package com.ithema.duotai2;

public class Person {
    //姓名，年龄，性别
    private String name;
    private int age;
    private String sex;
    public Person() {
    }
    public Person(String name, int age, String sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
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
    public String getSex() {
        return sex;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }
    //打印信息
    public void printInfo(){
        System.out.println("姓名：" + name + ", 年龄：" + age + ", 性别：" + sex);
    }
    //行为：驾驶
    public void drive(Vehicle vehicle){
        vehicle.move();
        if(vehicle instanceof Bicycle){
            Bicycle bicycle = (Bicycle) vehicle;
            bicycle.ringBell();
        }else if(vehicle instanceof Car){
            Car car = (Car) vehicle;
            car.honk();
        }else {
            System.out.println("其他车辆");
        }
    }
}
