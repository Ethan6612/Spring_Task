package com.javaee.reflection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 使用 Spring 容器加载配置文件，获取 Bean 对象
 */
public class ReflectionExample2 {
    public static void main(String[] args) {
        // 加载 Spring 配置文件
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        // 获取 Book1 Bean 对象
        Object book1 = context.getBean("book1");
        System.out.println("Book1: " + book1);

        // 获取 Book2 Bean 对象
        Object book2 = context.getBean("book2");
        System.out.println("Book2: " + book2);

        // 测试单例：两次获取的 Bean 对象是否为同一个实例
        Object book1Again = context.getBean("book1");
        System.out.println("\n=== 测试单例 ===");
        System.out.println("book1 地址：" + book1.hashCode());
        System.out.println("book1Again 地址：" + book1Again.hashCode());
        System.out.println("是否为同一实例：" + (book1 == book1Again));
    }
}
