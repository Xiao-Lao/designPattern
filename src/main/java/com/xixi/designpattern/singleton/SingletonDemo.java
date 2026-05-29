package com.xixi.designpattern.singleton;

import java.util.List;

/**
 * 单例模式演示类
 * 
 * 展示各种单例模式的使用方法、特性，以及通过 Singleton 接口实现的多态调用
 */
public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println("===== 单例模式演示 =====");
        
        System.out.println("\n1. 测试饿汉式单例:");
        BasicSingleton basicSingleton1 = BasicSingleton.getInstance();
        basicSingleton1.doSomething();
        
        BasicSingleton basicSingleton2 = BasicSingleton.getInstance();
        System.out.println("实例是否相同: " + (basicSingleton1 == basicSingleton2));
        
        System.out.println("\n2. 测试懒汉式单例:");
        System.out.println("获取实例前...");
        LazySingleton lazySingleton1 = LazySingleton.getInstance();
        lazySingleton1.doSomething();
        
        LazySingleton lazySingleton2 = LazySingleton.getInstance();
        System.out.println("实例是否相同: " + (lazySingleton1 == lazySingleton2));
        
        System.out.println("\n3. 测试枚举单例:");
        EnumSingleton enumSingleton1 = EnumSingleton.INSTANCE;
        enumSingleton1.setData("枚举单例数据");
        enumSingleton1.doSomething();
        
        EnumSingleton enumSingleton2 = EnumSingleton.INSTANCE;
        System.out.println("设置的数据: " + enumSingleton2.getData());
        System.out.println("实例是否相同: " + (enumSingleton1 == enumSingleton2));
        
        System.out.println("\n4. 通过 Singleton 接口统一调用:");
        List<Singleton> singletons = List.of(
                BasicSingleton.getInstance(),
                LazySingleton.getInstance(),
                EnumSingleton.INSTANCE
        );
        for (Singleton singleton : singletons) {
            singleton.doSomething();
        }
    }
}
