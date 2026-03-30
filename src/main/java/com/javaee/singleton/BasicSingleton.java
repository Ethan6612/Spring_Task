package com.javaee.singleton;

/**
 * 懒汉式单例模式
 * 特点：在第一次使用时才创建实例，实现懒加载
 */
public class BasicSingleton {
    // 静态变量，初始化为 null
    private static BasicSingleton instance = null;

    // 私有化构造方法
    private BasicSingleton() {
        System.out.println("BasicSingleton 实例已创建");
    }

    // 提供全局访问点，使用 synchronized 保证线程安全
    public static synchronized BasicSingleton getInstance() {
        if (instance == null) {
            instance = new BasicSingleton();
        }
        return instance;
    }
}
