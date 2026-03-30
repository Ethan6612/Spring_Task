package com.javaee.ioc.javaconfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Java 配置类
 */
@Configuration
@ComponentScan(basePackages = "com.javaee.ioc.annotation")
public class AppConfig {
    // 使用注解扫描，自动发现 @Component 标记的类
}
