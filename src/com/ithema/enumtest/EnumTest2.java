package com.ithema.enumtest;

public class EnumTest2 {
    static void main() {
//        OrderState o1 = OrderState.PAYMENT_SUCCESS;
//        System.out.println(o1.getName());
        //values()方法返回一个包含所有枚举常量的数组
        OrderState[] values = OrderState.values();
        for (OrderState value : values) {
            System.out.println(value.getName());
        }
        OrderState shipper = OrderState.valueOf("PAYMENT_SUCCESS");
        System.out.println(shipper);
    }
}
