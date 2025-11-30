package com.itzxy.mapper;

import com.itzxy.pojo.Manager;
import com.itzxy.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    void UserLogin(User user);
    void MangerLogin(Manager manager);
}
