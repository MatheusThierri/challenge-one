package com.devsuperiorschool.challenge_one.entities;

public class Order {
    private int code;
    private double valueBasic;
    private double discount;

    public Order() {
    }

    public Order (int code, double valueBasic, double discount) {
        this.code = code;
        this.valueBasic = valueBasic;
        this.discount = discount;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public double getValueBasic() {
        return valueBasic;
    }

    public void setValueBasic(double valueBasic) {
        this.valueBasic = valueBasic;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
