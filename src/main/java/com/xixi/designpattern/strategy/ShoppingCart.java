package com.xixi.designpattern.strategy;

import java.util.ArrayList;
import java.util.List;

/**
 * 上下文类 - 购物车
 *
 * 持有一个策略对象的引用，通过策略接口与具体策略交互。
 * 客户端可以在运行时动态切换支付策略，而无需修改购物车本身的代码。
 */
public class ShoppingCart {
    private final List<Item> items;
    private PaymentStrategy paymentStrategy;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public double calculateTotal() {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        double total = calculateTotal();
        if (paymentStrategy == null) {
            throw new IllegalStateException("未设置支付策略，请先调用 setPaymentStrategy()");
        }
        paymentStrategy.pay(total);
    }

    /**
     * 购物车中的商品
     */
    public static class Item {
        private final String name;
        private final double price;

        public Item(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }
    }
}
