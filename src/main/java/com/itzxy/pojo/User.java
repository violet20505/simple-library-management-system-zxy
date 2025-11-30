package com.itzxy.pojo;

public class User {
    private Integer id;
    private String userName;
    private String password;
    private String job;
    private String createTime;

    public User() {
    }

    public User(Integer id, String userName, String password, String job, String createTime) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.job = job;
        this.createTime = createTime;
    }

    /**
     * 获取
     *
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     *
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     *
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * 设置
     *
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 获取
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     *
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取
     *
     * @return job
     */
    public String getJob() {
        return job;
    }

    /**
     * 设置
     *
     * @param job
     */
    public void setJob(String job) {
        this.job = job;
    }

    /**
     * 获取
     *
     * @return createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     *
     * @param createTime
     */
    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String toString() {
        return "User{id = " + id + ", userName = " + userName + ", password = " + password + ", job = " + job + ", createTime = " + createTime + "}";
    }

}
