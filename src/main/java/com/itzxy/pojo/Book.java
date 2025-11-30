package com.itzxy.pojo;

public class Book {
    private int id;
    private String bookName;
    private String author;
    private String publisher;
    private String category;
    private int stock;
    private int borrowCount;
    private String cover;

    public Book() {
    }

    public Book(int id, String bookName, String author, String publisher, String category, int stock, int borrowCount, String cover) {
        this.id = id;
        this.bookName = bookName;
        this.author = author;
        this.publisher = publisher;
        this.category = category;
        this.stock = stock;
        this.borrowCount = borrowCount;
        this.cover = cover;
    }

    /**
     * 获取
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取
     * @return bookName
     */
    public String getBookName() {
        return bookName;
    }

    /**
     * 设置
     * @param bookName
     */
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    /**
     * 获取
     * @return author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * 设置
     * @param author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * 获取
     * @return publisher
     */
    public String getPublisher() {
        return publisher;
    }

    /**
     * 设置
     * @param publisher
     */
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    /**
     * 获取
     * @return category
     */
    public String getCategory() {
        return category;
    }

    /**
     * 设置
     * @param category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * 获取
     * @return stock
     */
    public int getStock() {
        return stock;
    }

    /**
     * 设置
     * @param stock
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * 获取
     * @return borrowCount
     */
    public int getBorrowCount() {
        return borrowCount;
    }

    /**
     * 设置
     * @param borrowCount
     */
    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    /**
     * 获取
     * @return cover
     */
    public String getCover() {
        return cover;
    }

    /**
     * 设置
     * @param cover
     */
    public void setCover(String cover) {
        this.cover = cover;
    }

    public String toString() {
        return "Book{id = " + id + ", bookName = " + bookName + ", author = " + author + ", publisher = " + publisher + ", category = " + category + ", stock = " + stock + ", borrowCount = " + borrowCount + ", cover = " + cover + "}";
    }
}
