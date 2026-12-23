package com.ithema.work2;

public class test2 {
    static void main() {
        Employee e1 = new Employee(1, "张三");
        System.out.println(e1.getId() + " " + e1.getName() + " " + e1.getDepartment());
        e1.work();

        System.out.println("-------------------------------");
        AdminStaff a1 = new AdminStaff(2, "李四", "行政部");
        System.out.println(a1.getId() + " " + a1.getName() + " " + a1.getDepartment());
        a1.work();

        System.out.println("-------------------------------");
        Lecturer l1 = new Lecturer(3, "王五", "教研部", "讲课");
        System.out.println(l1.getId() + " " + l1.getName() + " " + l1.getDepartment() + " " + l1.getJob());
        l1.work();

        System.out.println("-------------------------------");
        Lecturer l2 = new Lecturer(4, "赵六", "教研部", "上岗培训");
        System.out.println(l2.getId() + " " + l2.getName() + " " + l2.getDepartment() + " " + l2.getJob());
        l2.work();

        System.out.println("-------------------------------");
        Tutor t1 = new Tutor(5, "孙七", "教研部", "辅助讲师培训以及考试相关");
        System.out.println(t1.getId() + " " + t1.getName() + " " + t1.getDepartment() + " " + t1.getJob());
        t1.work();
    }
}
