package com.itzxy.service;

import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;

import java.util.List;

public interface LoginService {
    void UserLogin(User user);
    void managerLogin(Manager manager);

    String register(User user);

    User selectByUserName(String userName);

    Manager selectByManagerName(String managerName);

    List<User> check();
}
