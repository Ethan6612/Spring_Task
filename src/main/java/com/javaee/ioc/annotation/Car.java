package com.javaee.ioc.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * 汽车类，注入 Engine
 */
@Component
public class Car {
    @Autowired
    @Qualifier("v6Engine")
    private Engine engine;

    public void drive() {
        System.out.println("准备开车...");
        engine.run();
        System.out.println("车开走了！");
    }

    public Engine getEngine() {
        return engine;
    }
}
