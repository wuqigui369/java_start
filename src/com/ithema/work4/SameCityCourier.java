package com.ithema.work4;

public class SameCityCourier extends Express {
    public SameCityCourier() {
    }

    public SameCityCourier(String number, int weight, String recipient) {
        super(number, weight, recipient);
    }
    @Override
    public int calculateFee() {
        return super.getWeight() * 10 + 10;
    }
}
