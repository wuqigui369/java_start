package com.ithema.work4;

public class Express {
    //单号
    private String number;
    //重量
    private int weight;
    //收件人
    private String recipient;

    public Express() {
    }

    public Express(String number, int weight, String recipient) {
        this.number = number;
        this.weight = weight;
        this.recipient = recipient;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    //计算快递费用，每公斤10元
    public int calculateFee() {
        return weight * 10;
    }
}
