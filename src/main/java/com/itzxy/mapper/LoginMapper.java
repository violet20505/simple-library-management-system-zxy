package com.itzxy.mapper;

import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LoginMapper {
    User selectByUserName(String userName);

    void UserLogin(User user);
    void MangerLogin(Manager manager);

    Integer checkUserNameExist(String userName);

    void register(User user);

    Manager selectByManagerName(String managerName);

    List<User> check();
}
