package com.javaee.myannotation;

import java.lang.reflect.Method;

/**
 * 主程序，测试@Log 注解功能
 */
public class Main {
    public static void main(String[] args) {
        try {
            // 创建 UserService 对象
            UserService userService = new UserService();
            
            System.out.println("=== 测试带有@Log 注解的方法 ===\n");
            
            // 调用带@Log 注解的 addUser 方法
            LogProcessor.processWithLog(userService, "addUser", "张三");
            
            // 调用带@Log 注解的 deleteUser 方法
            LogProcessor.processWithLog(userService, "deleteUser", "李四");
            
            System.out.println("=== 测试没有@Log 注解的方法 ===\n");
            
            // 调用不带@Log 注解的 updateUser 方法
            LogProcessor.processWithLog(userService, "updateUser", "王五");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}