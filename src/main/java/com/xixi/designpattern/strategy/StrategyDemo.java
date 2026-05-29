package com.xixi.designpattern.strategy;

/**
 * 策略模式演示类
 *
 * 展示如何使用策略模式在运行时动态切换支付算法。
 * 同一个购物车可以根据用户选择使用不同的支付方式结账，
 * 而无需修改购物车或支付逻辑本身。
 */
public class StrategyDemo {
    public static void main(String[] args) {
        System.out.println("===== 策略模式演示 =====\n");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new ShoppingCart.Item("Java编程思想", 108.0));
        cart.addItem(new ShoppingCart.Item("设计模式", 89.0));
        cart.addItem(new ShoppingCart.Item("重构", 79.0));
        System.out.println("购物车总价: " + cart.calculateTotal() + " 元\n");

        System.out.println("--- 使用信用卡支付 ---");
        cart.setPaymentStrategy(new CreditCardPayment("6222021234567890", "张三"));
        cart.checkout();

        System.out.println("\n--- 切换为支付宝支付 ---");
        cart.setPaymentStrategy(new AlipayPayment("zhangsan@alipay.com"));
        cart.checkout();

        System.out.println("\n--- 切换为微信支付 ---");
        cart.setPaymentStrategy(new WeChatPayment("zhangsan_wx"));
        cart.checkout();
    }
}
