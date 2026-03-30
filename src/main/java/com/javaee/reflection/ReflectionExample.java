package com.javaee.reflection;

public class ReflectionExample {
    public static void main(String[] args) throws Exception {
        // 使用反射机制获取 Book 类的 Class 对象
        Class<?> bookClass = Class.forName("com.javaee.reflection.Book");

        // 使用默认无参构造方法创建 Book 对象
        Object book = bookClass.getDeclaredConstructor().newInstance();

        // 获取 setTitle 方法，并使用反射设置属性值
        bookClass.getMethod("setTitle", String.class).invoke(book, "Java 编程思想");
        bookClass.getMethod("setAuthor", String.class).invoke(book, "Bruce Eckel");
        bookClass.getMethod("setPrice", Double.class).invoke(book, 79.0);
        bookClass.getMethod("setPress", String.class).invoke(book, "机械工业出版社");

        // 输出书籍信息
        System.out.println(book.toString());
    }
        
}
