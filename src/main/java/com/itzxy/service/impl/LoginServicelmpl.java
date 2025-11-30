package com.itzxy.service.impl;

import com.itzxy.mapper.LoginMapper;
import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;
import com.itzxy.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class LoginServicelmpl implements LoginService {

    @Autowired
    private LoginMapper LoginMapper;


    @Override
    public void UserLogin(User user) {
        LoginMapper.UserLogin(user);
    }

    @Override
    public void managerLogin(Manager manager) {
        LoginMapper.MangerLogin(manager);
    }
}
