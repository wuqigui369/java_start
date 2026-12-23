package com.ithema.tooclass;

public class Test {
    public static void main(String[] args) {
        ArrayUitl.printArray(new int[]{13, 21, 32, 44, 33, 15});

        int [] array = {113, 221, 321, 443, 135};
        ArrayUitl.printArray(array);
        double average = ArrayUitl.getAverage(array);
        System.out.print("Average: " + average);
    }
}
