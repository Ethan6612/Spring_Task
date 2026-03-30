package com.javaee.myannotation;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日志处理器，处理带有@Log 注解的方法
 */
public class LogProcessor {

    /**
     * 处理带有@Log 注解的方法，输出方法调用时间和执行时间
     * @param obj 要执行的对象实例
     * @param methodName 方法名
     * @param args 方法参数
     * @return 方法执行结果
     * @throws Exception 可能抛出的异常
     */
    public static Object processWithLog(Object obj, String methodName, Object... args) throws Exception {
        // 获取 Class 对象
        Class<?> clazz = obj.getClass();
        
        // 查找方法
        Method method = null;
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(methodName)) {
                method = m;
                break;
            }
        }
        
        if (method == null) {
            throw new NoSuchMethodException("方法 " + methodName + " 不存在");
        }
        
        // 检查是否有@Log 注解
        if (method.isAnnotationPresent(Log.class)) {
            Log logAnnotation = method.getAnnotation(Log.class);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            
            System.out.println("===== @Log 注解日志 =====");
            System.out.println("方法名：" + methodName);
            System.out.println("注解值：" + logAnnotation.value());
            System.out.println("开始时间：" + sdf.format(new Date()));
            
            long startTime = System.currentTimeMillis();
            
            // 设置方法可访问
            method.setAccessible(true);
            
            // 执行方法
            Object result = method.invoke(obj, args);
            
            long endTime = System.currentTimeMillis();
            
            System.out.println("结束时间：" + sdf.format(new Date()));
            System.out.println("执行耗时：" + (endTime - startTime) + "ms");
            System.out.println("========================\n");
            
            return result;
        } else {
            // 没有注解，直接执行
            method.setAccessible(true);
            return method.invoke(obj, args);
        }
    }
}