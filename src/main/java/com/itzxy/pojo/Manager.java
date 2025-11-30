package com.itzxy.pojo;

public class Manager {
    private Integer id;
    private String managerName;
    private String password;

    public Manager() {
    }

    public Manager(Integer id, String managerName, String password) {
        this.id = id;
        this.managerName = managerName;
        this.password = password;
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
     * @return managerName
     */
    public String getManagerName() {
        return managerName;
    }

    /**
     * 设置
     * @param managerName
     */
    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    /**
     * 获取
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public String toString() {
        return "Manager{id = " + id + ", managerName = " + managerName + ", password = " + password + "}";
    }
}
