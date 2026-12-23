package com.ithema.interfacedemo1;

public class test {
    static void main() {
        PingpangSporter pingpangSporter = new PingpangSporter("张三", 20);
        pingpangSporter.speak();
        pingpangSporter.study();
        PingpangCoach pingpangCoach = new PingpangCoach("李四", 30);
        pingpangCoach.speak();
        pingpangCoach.train();
    }
}
