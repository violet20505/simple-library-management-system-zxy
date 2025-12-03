package com.itzxy.pojo;

public class UserBorrowingBooks {
    private Integer id;
    private String userId;
    private String bookId;
    private String bookName;
    private String createTime;
    private String dueTime;
    private String returnTime;

    public UserBorrowingBooks() {
    }

    public UserBorrowingBooks(Integer id, String userId, String bookId, String createTime, String dueTime, String returnTime) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.createTime = createTime;
        this.dueTime = dueTime;
        this.returnTime = returnTime;
    }

    public UserBorrowingBooks(Integer id, String userId, String bookId, String bookName, String createTime, String dueTime, String returnTime) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.createTime = createTime;
        this.dueTime = dueTime;
        this.returnTime = returnTime;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return userId
     */
    public String getUserId() {
        return userId;
    }

    /**
     * 设置
     * @param userId
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * 获取
     * @return bookId
     */
    public String getBookId() {
        return bookId;
    }

    /**
     * 设置
     * @param bookId
     */
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    /**
     * 获取
     * @return createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return dueTime
     */
    public String getDueTime() {
        return dueTime;
    }

    /**
     * 设置
     * @param dueTime
     */
    public void setDueTime(String dueTime) {
        this.dueTime = dueTime;
    }

    /**
     * 获取
     * @return returnTime
     */
    public String getReturnTime() {
        return returnTime;
    }

    /**
     * 设置
     * @param returnTime
     */
    public void setReturnTime(String returnTime) {
        this.returnTime = returnTime;
    }

    public String toString() {
        return "UserBorrowingBooks{id = " + id + ", userId = " + userId + ", bookId = " + bookId + ", createTime = " + createTime + ", dueTime = " + dueTime + ", returnTime = " + returnTime + "}";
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
}
