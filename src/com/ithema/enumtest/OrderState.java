package com.ithema.enumtest;

public enum OrderState {

    PAYMENT_PENDING("待支付"),
    PAYMENT_SUCCESS("支付成功"),
    PAYMENT_FAILURE("支付失败");
    private  String name;
    OrderState(String name) {
//        System.out.println("代码跑了吗?"+name);
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
