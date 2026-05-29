package com.xixi.designpattern.strategy;

/**
 * 具体策略 - 支付宝支付
 *
 * 封装支付宝支付算法的具体实现。
 */
public class AlipayPayment implements PaymentStrategy {
    private final String account;

    public AlipayPayment(String account) {
        this.account = account;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用支付宝支付 " + amount + " 元");
        System.out.println("  支付宝账户: " + account);
    }
}
