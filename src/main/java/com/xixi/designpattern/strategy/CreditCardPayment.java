package com.xixi.designpattern.strategy;

/**
 * 具体策略 - 信用卡支付
 *
 * 封装信用卡支付算法的具体实现。
 */
public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        String masked = "****" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("使用信用卡支付 " + amount + " 元");
        System.out.println("  持卡人: " + cardHolder + ", 卡号: " + masked);
    }
}
