package com.xixi.designpattern.singleton;

/**
 * 单例模式 - 通用接口
 *
 * 所有单例实现都应实现此接口，以统一对外暴露的行为。
 * 由于枚举单例无法继承抽象类，因此使用接口作为公共类型。
 */
public interface Singleton {
    /**
     * 执行单例的业务逻辑
     */
    void doSomething();
}
