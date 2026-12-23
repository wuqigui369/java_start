package com.ithema.work3;

public class Test3 {
    static void main() {
        Goods g1 = new Goods("Apple", 160000);
        g1.showInfo();

        System.out.println("--------------------------------------------------");
        Electronics e1 = new Electronics("拯救者y9000p", 9999, "联想", "游戏本");
        e1.showInfo();

        System.out.println("--------------------------------------------------");
        Clothes c1 = new Clothes("T-shirt", 199.99, "M", "Black");
        c1.showInfo();
    }
}
