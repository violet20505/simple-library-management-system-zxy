package com.itzxy.service.impl;

import com.itzxy.mapper.LoginMapper;
import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;
import com.itzxy.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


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

    @Override
    public String register(User user) {
        // 注册方法（加事务，避免脏数据）

        // 1. 校验用户名是否为空
        if (user.getUserName() == null || user.getUserName().trim().isEmpty()) {
           return "用户名不能为空！";
       }
       // 2. 校验密码是否为空
       if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
           return "密码不能为空！";
       }
       // 3. 检查用户名是否已存在
       int count = LoginMapper.checkUserNameExist(user.getUserName());
       if (count > 0) {
           return "用户名已存在！";
       }
       // 4. （可选）密码加密（实际项目建议加密，比如MD5/BCrypt）
       // user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));

       // 5. 执行注册
       LoginMapper.register(user);
       return "success";
    }

    @Override
    public User selectByUserName(String userName) {
        User user = LoginMapper.selectByUserName(userName);
        return user;
    }

    @Override
    public Manager selectByManagerName(String managerName) {
        Manager manager = LoginMapper.selectByManagerName(managerName);
        return manager;
    }

    @Override
    public List<User> check() {
        List<User> check = LoginMapper.check();
        return check;
    }

}
