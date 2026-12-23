package com.ithema.oop_extends.test6;

public class Test6 {
    static void main() {
        //研究生
        GraduateStudent gs = new GraduateStudent("张三", 24, "网络安全");
        System.out.println(gs.getName() + " ," + gs.getAge() + " ," + gs.getGrade());
        gs.study();
        gs.sleep();

        System.out.println("-------------------------------------------------");

        //本科生
        UndergraduateStudent us = new UndergraduateStudent("王秋", 18, "软件工程");
        System.out.println(us.getName() + " ," + us.getAge() + " ," + us.getGrade());
        us.study();
        us.sleep();

        System.out.println("-------------------------------------------------");
        //专业教师
        MajorTeacher mt = new MajorTeacher("张老师", 40, "网络安全学科");
        System.out.println(mt.getName() + " ," + mt.getAge() + " ," + mt.getSubject());
        mt.teach();

        System.out.println("-------------------------------------------------");
        //公共教师
        GenEdTeacher gt = new GenEdTeacher("李老师", 35);
        System.out.println(gt.getName() + " ," + gt.getAge());
        gt.teach();
    }
}
