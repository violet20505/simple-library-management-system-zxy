package com.itzxy.controller;

import com.itzxy.mapper.LoginMapper;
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

    private static Logger logger = LoggerFactory.getLogger(LoginController.class);
    @Autowired
    private BookService bookService;

    /**
     * 登录
     * @param user
     * @return
     */
    @PostMapping("/api/user/login")
    public Result userLogin(@RequestBody User user){
        logger.info("用户登录：{}",user);

        String userName = user.getUserName();
        String password = user.getPassword();
        // 1. 根据用户名查询数据库中的用户信息
        User dbUser = LoginService.selectByUserName(userName);
        if (dbUser == null) {
            return Result.error("用户名或密码错误");
        }

        // 2. 校验密码（假设数据库中存储的是加密后的密码，需用相同加密方式比对）
        // 示例：若密码是明文存储（不推荐），直接比对；若加密（如MD5/BCrypt），需用加密工具校验
        if (!password.equals(dbUser.getPassword())) { // 实际应使用加密校验（如BCrypt.checkpw）
            return Result.error("用户名或密码错误");
        }

        String userJwt= JwtUtils.generateJwtWithRole(userName,"user");
        return Result.success(userJwt);
    }

    @PostMapping("/api/manager/login")
    public Result managerLogin(@RequestBody Manager manager){
        logger.info("管理登录：{}", manager);

        String managerName = manager.getManagerName();
        String password = manager.getPassword();

        Manager dbManager = LoginService.selectByManagerName(managerName);
        if (dbManager == null) {
            return Result.error("管理员账号不存在");
        }

        // 2. 校验密码
        if (!password.equals(dbManager.getPassword())) { // 同样建议加密存储+加密校验
            return Result.error("密码错误");
        }

        String userJwt= JwtUtils.generateJwtWithRole(managerName,"manager");
        return Result.success(userJwt);
    }

    @PostMapping("/api/login")
    public Result register(@RequestBody User user){
        String register = LoginService.register(user);
        return Result.success(register);
    }
}
