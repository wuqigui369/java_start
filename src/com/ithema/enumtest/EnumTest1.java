package com.ithema.enumtest;

public class EnumTest1 {
    static void main() {
        OrderState O1 = OrderState.PAYMENT_SUCCESS;
        System.out.println(O1.getName());

        switch (O1){
            case PAYMENT_PENDING -> System.out.println("待支付状态");
            case PAYMENT_SUCCESS -> System.out.println("支付成功状态");
            case PAYMENT_FAILURE -> System.out.println("支付失败状态");
        }

    }

}
