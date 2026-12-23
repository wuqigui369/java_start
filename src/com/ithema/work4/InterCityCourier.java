package com.ithema.work4;

public class InterCityCourier extends Express {
    public InterCityCourier() {
    }

    public InterCityCourier(String number, int weight, String recipient) {
        super(number, weight, recipient);
    }

    @Override
    public int calculateFee() {
        return super.getWeight() * 10 + 15;
    }
}
