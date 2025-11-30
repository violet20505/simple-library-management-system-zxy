package com.itzxy.service;

import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;

public interface LoginService {
    void UserLogin(User user);
    void managerLogin(Manager manager);
}
