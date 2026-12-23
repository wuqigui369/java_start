package com.ithema.tooclass;

public class ArrayUitl {
    //数组工具类
    private ArrayUitl() {
    }
    public static void printArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1){
                System.out.print(array[i]+"]");
            }
            else {
                System.out.print(array[i] + ", ");
            }
        }
        System.out.println();
    }
    //方法2：可以用字符串拼接

    //返回数组的平均分：
    public static double getAverage(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum * 1.0 / array.length;//返回平均分double
    }
}
