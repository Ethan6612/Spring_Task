package com.javaee.ioc.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 测试 Spring 容器中的 Greeting Bean
 */
public class GreetingBeanTest {
    public static void main(String[] args) {
        // 加载 Spring 配置文件
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        // 获取 Robot Bean
        Robot robot = (Robot) context.getBean("robot");

        // 测试 Robot 是否注入了 CantoneseGreeting
        System.out.println("=== 测试 Robot 的 greeting ===");
        robot.sayHello();

        // 验证注入的是 CantoneseGreeting
        System.out.println("\n=== 验证注入类型 ===");
        System.out.println("greeting 的实际类型：" + robot.getGreeting().getClass().getName());
        System.out.println("是否为 CantoneseGreeting: " + (robot.getGreeting() instanceof CantoneseGreeting));
    }
}