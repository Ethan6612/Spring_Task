package com.javaee.reflection;

public class Book {
    String title;    // 书名
    String author;   // 作者
    Double price;   // 价格
    String press;    // 出版社

    public Book() {
    }

    public Book(String title, String author, Double price, String press) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.press = press;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getPress() {
        return press;
    }

    public void setPress(String press) {
        this.press = press;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", press='" + press + '\'' +
                '}';
    }
}
