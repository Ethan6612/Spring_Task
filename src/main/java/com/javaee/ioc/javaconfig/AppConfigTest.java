package com.javaee.ioc.javaconfig;

import com.javaee.ioc.annotation.Car;
import com.javaee.ioc.annotation.V6Engine;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * 测试 Java 配置类的 Bean 对象装配
 */
public class AppConfigTest {
    public static void main(String[] args) {
        // 使用 Java 配置类加载 Spring 容器
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // 获取 Car Bean
        Car car = (Car) context.getBean("car");

        // 测试 Car 是否注入了 V6Engine
        System.out.println("=== 测试 Car 的 engine（Java 配置）===");
        car.drive();

        // 验证注入的是 V6Engine
        System.out.println("\n=== 验证注入类型 ===");
        System.out.println("engine 的实际类型：" + car.getEngine().getClass().getName());
        System.out.println("是否为 V6Engine: " + (car.getEngine() instanceof V6Engine));
    }
}
