package com.xixi.designpattern.strategy;

/**
 * 策略模式 - 策略接口
 *
 * 定义所有支付策略必须实现的通用接口。
 * 上下文（ShoppingCart）通过此接口与具体策略交互，
 * 从而实现算法的可替换性。
 */
public interface PaymentStrategy {
    /**
     * 执行支付操作
     *
     * @param amount 支付金额
     */
    void pay(double amount);
}
