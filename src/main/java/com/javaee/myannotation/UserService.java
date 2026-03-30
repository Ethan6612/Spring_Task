package com.javaee.myannotation;

/**
 * 用户服务类，用于测试@Log 注解
 */
public class UserService {
    
    @Log("添加用户")
    public void addUser(String username) {
        System.out.println("正在添加用户：" + username);
        try {
            Thread.sleep(100); // 模拟业务处理时间
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("用户 " + username + " 添加成功！");
    }
    
    @Log("删除用户")
    public void deleteUser(String username) {
        System.out.println("正在删除用户：" + username);
        try {
            Thread.sleep(50); // 模拟业务处理时间
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("用户 " + username + " 删除成功！");
    }
    
    // 没有@Log 注解的方法
    public void updateUser(String username) {
        System.out.println("正在更新用户：" + username);
        System.out.println("用户 " + username + " 更新成功！");
    }
}