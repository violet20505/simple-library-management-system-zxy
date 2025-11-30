package com.itzxy.controller;

import com.itzxy.pojo.User;
import com.itzxy.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController

public class ManagerController {
    @Autowired
    LoginService loginService;
    @GetMapping("/api/manager/checkUser")
    private List<User> users(){
        List<User> check = loginService.check();
        return check;
    }
}
