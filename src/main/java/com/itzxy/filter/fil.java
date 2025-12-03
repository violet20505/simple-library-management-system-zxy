package com.itzxy.filter;

import com.alibaba.fastjson2.JSON;
import com.itzxy.pojo.Result;
import com.itzxy.service.BookService;
import com.itzxy.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
@WebFilter(urlPatterns = "/*")
public class fil implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(fil.class);

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String url = request.getRequestURI().toString();
        logger.info("uri:{}", url);

        if (url.contains("login")) {
            filterChain.doFilter(request, response);
            return;
        }


        String jwtToken = request.getHeader("jwt-token");
        logger.info("jwt-token:{}", jwtToken);
        // 对象转JSON（格式化输出）
//        String jsonStr = JSON.toJSONString(user, true);
//        System.out.println("对象转JSON：\n" + jsonStr);

        if (JwtUtils.isJwtExpired(jwtToken)) {
            Result error = Result.error("NOT_LOGIN");
            String notLogin = JSON.toJSONString(error);
            response.getWriter().write(notLogin);
            return;
        }
        if (jwtToken == null) {
            logger.info("token为空");
            Result error = Result.error("NOT_LOGIN");
            String notLogin = JSON.toJSONString(error);
            response.getWriter().write(notLogin);
            return;
        }

        String role = JwtUtils.getRoleFromJwt(jwtToken);
        if (role == null) {
            Result error = Result.error("NOT_LOGIN");
            String notLogin = JSON.toJSONString(error);
            response.getWriter().write(notLogin);
            return;
        }

        if (request.getRequestURI().startsWith("/api/manager/") && !JwtUtils.ROLE_ADMIN.equals(role)) {

            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/json; charset=utf-8");

            Result error = Result.error("无管理端权限");
            response.getWriter().write(JSON.toJSONString(error));
            return;
        }

        if (request.getRequestURI().startsWith("/api/user/") && !JwtUtils.ROLE_USER.equals(role)) {

            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/json; charset=utf-8");


            Result error = Result.error("无权限");
            response.getWriter().write(JSON.toJSONString(error));
            return;// 返回403：无权限
        }
        filterChain.doFilter(request, response);
    }
}