package com.javaee.singleton;

/**
 * Created by jingbin on 2016/10/27.
 * 1.单例模式的饿汉式 [可用]
 * (1)私有化该类的构造函数
 * (2)通过 new 在本类中创建一个本类对象
 * (3)定义一个公有的方法，将在该类中所创建的对象返回
 * <p>
 * 优点：从它的实现中我们可以看到，这种方式的实现比较简单，在类加载的时候就完成了实例化，避免了线程的同步问题。
 * 缺点：由于在类加载的时候就实例化了，所以没有达到 Lazy Loading(懒加载) 的效果，也就是说可能我没有用到这个实例，但是它
 * 也会加载，会造成内存的浪费 (但是这个浪费可以忽略，所以这种方式也是推荐使用的)。
 */
public class HungrySingleton {
    // 饿汉式：在类加载时就创建实例
    private static final HungrySingleton instance = new HungrySingleton();

    // 私有化构造方法
    private HungrySingleton() {
        System.out.println("HungrySingleton 实例已创建");
    }

    // 提供全局访问点
    public static HungrySingleton getInstance() {
        return instance;
    }
}
