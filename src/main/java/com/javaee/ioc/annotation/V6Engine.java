package com.javaee.ioc.annotation;

import org.springframework.stereotype.Component;

/**
 * V6 引擎实现
 */
@Component
public class V6Engine implements Engine {
    @Override
    public void run() {
        System.out.println("V6 引擎正在运行...");
    }
}
