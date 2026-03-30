package com.javaee.ioc.xml;

/**
 * 广东话问候实现
 */
public class CantoneseGreeting implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("早晨啊！食咗饭未啊？");
        System.out.println("得闲饮茶啦！");
        System.out.println("身体健康，万事胜意！");
    }
}
