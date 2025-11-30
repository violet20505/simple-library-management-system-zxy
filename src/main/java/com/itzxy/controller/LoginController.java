package com.itzxy.controller;

import com.itzxy.pojo.Manager;
import com.itzxy.pojo.Result;
import com.itzxy.pojo.User;
import com.itzxy.service.BookService;
import com.itzxy.service.LoginService;
import com.itzxy.utils.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    private LoginService LoginService;


    private static Logger logger = LoggerFactory.getLogger(BookService.class);

    /**
     * 登录
     * @param user
     * @return
     */
    @PostMapping("/api/user/login")
    public Result userLogin(@RequestBody User user){
        logger.info("用户登录：{}",user);


        Integer id = user.getId();
        String userId=id.toString();

        String userJwt= JwtUtils.generateJwtWithRole(userId,"user");
        return Result.success(userJwt);
    }

    @PostMapping("/api/manager/login")
    public Result managerLogin(@RequestBody Manager manager){
        logger.info("管理登录：{}", manager);

        Integer id = manager.getId();
        String managerId=id.toString();

        String userJwt= JwtUtils.generateJwtWithRole(managerId,"manager");
        return Result.success(userJwt);
    }
}
