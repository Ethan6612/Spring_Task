package com.javaee.singleton;

/**
 * 单例模式测试类
 */
public class SingletonTest {
    public static void main(String[] args) {
        System.out.println("=== 测试懒汉式单例模式 ===");
        BasicSingleton singleton1 = BasicSingleton.getInstance();
        BasicSingleton singleton2 = BasicSingleton.getInstance();
        
        System.out.println("singleton1 地址：" + singleton1.hashCode());
        System.out.println("singleton2 地址：" + singleton2.hashCode());
        System.out.println("是否为同一实例：" + (singleton1 == singleton2));
        
        System.out.println("\n=== 测试饿汉式单例模式 ===");
        HungrySingleton hungry1 = HungrySingleton.getInstance();
        HungrySingleton hungry2 = HungrySingleton.getInstance();
        
        System.out.println("hungry1 地址：" + hungry1.hashCode());
        System.out.println("hungry2 地址：" + hungry2.hashCode());
        System.out.println("是否为同一实例：" + (hungry1 == hungry2));
    }
}
