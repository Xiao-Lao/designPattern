package com.xixi.designpattern.strategy;

/**
 * 具体策略 - 微信支付
 *
 * 封装微信支付算法的具体实现。
 */
public class WeChatPayment implements PaymentStrategy {
    private final String wechatId;

    public WeChatPayment(String wechatId) {
        this.wechatId = wechatId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用微信支付 " + amount + " 元");
        System.out.println("  微信号: " + wechatId);
    }
}
