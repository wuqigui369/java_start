package com.ithema.work4;

public class Test4 {
    static void main() {
        SameCityCourier s1 = new SameCityCourier("001", 5, "张三");
        System.out.println("快递单号：" + s1.getNumber() + ", 重量：" + s1.getWeight() + ", 收件人：" + s1.getRecipient() + ", 费用：" + s1.calculateFee());
        InterCityCourier s2 = new InterCityCourier("002", 5, "张三");
        System.out.println("快递单号：" + s2.getNumber() + ", 重量：" + s2.getWeight() + ", 收件人：" + s2.getRecipient() + ", 费用：" + s2.calculateFee());
    }
}
