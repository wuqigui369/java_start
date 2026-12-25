package com.ithema.studystring;

import java.util.Scanner;

public class Test1 {

    /*
        String字符串的比较不能使用==，因为==比较的是地址，而String字符串比较的是内容，所以应该使用equals()方法
        equals()方法完全一样，返回true，否则返回false
        equalsIgnoreCase()方法忽略大小写
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    //简易登录功能，对比账号密码，三次机会，输对显示登陆成功，输错显示还有登录失败还有几次机会，三次后锁定
        for (int i = 1; i <= 3; i++) {
            String username = "zhangsan";
            String password = "123456";

            System.out.println("请输入账号：");
            String inputUsername = sc.next();
            System.out.println("请输入密码：");
            String inputPassword = sc.next();
            boolean result = username.equals(inputUsername) && password.equals(inputPassword);
            if (result) {
                System.out.println("登录成功");
                break;
            } else if (i < 3){

                System.out.println("登录失败，还有" + (3 - i) + "次机会");
            }else {
                System.out.println("登录失败，账号已锁定");
            }

        }
        }


}
