package com.javaee.ioc.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 测试 Car Bean 的依赖注入
 */
public class CarBeanTest {
    public static void main(String[] args) {
        // 加载 Spring 配置文件
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        // 获取 Car Bean
        Car car = (Car) context.getBean("car");

        // 测试 Car 是否注入了 V6Engine
        System.out.println("=== 测试 Car 的 engine ===");
        car.drive();

        // 验证注入的是 V6Engine
        System.out.println("\n=== 验证注入类型 ===");
        System.out.println("engine 的实际类型：" + car.getEngine().getClass().getName());
        System.out.println("是否为 V6Engine: " + (car.getEngine() instanceof V6Engine));
    }
}
