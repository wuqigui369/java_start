package com.ithema.studystring;

public class TEST {
    static void main() {
        //String的注意点：字符串内容不可变，他在对象创建后不可被更改。
        //常见创建字符串的方式：

        //1直接赋值
        String str1 = "abc";
        System.out.println(str1);

        //2.new关键字 无参
        String str2 = new String();
        System.out.println("--"+str2+"@@");//输出--@@

        //3.new关键字 有参（参数为字符串）
        String str3 = new String("abc");
        System.out.println(str3);//输出:abc:

        //4.new关键字 有参（参数为字符数组）
        char[] arr = {'a','b','c'};
        String str4 = new String(arr);
        System.out.println(str4);//输出abc

        //5.new关键字 有参（参数为字节数组）
        byte[] bytes = {97, 98, 99, 100};
        String str5 = new String(bytes);
        System.out.println(str5);//输出abcd
    }
}
