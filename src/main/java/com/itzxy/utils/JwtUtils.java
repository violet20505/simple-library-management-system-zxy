package com.itzxy.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class JwtUtils {

    // 1. 原有核心常量（保留）
    private static String signKey = "itzxy";
    private static Long expire = 43200000L;

    // 2. 新增：角色相关常量（区分管理端/用户端）
    public static final String ROLE_KEY = "role";
    public static final String ROLE_ADMIN = "manager";
    public static final String ROLE_USER = "user";

    public static String generateJwt(Map<String, Object> claims) {
        String jwt = Jwts.builder()
                .addClaims(claims)//自定义数据                      // 自定义载荷
                .signWith(SignatureAlgorithm.HS256, signKey) // 签名算法，密钥
                .setExpiration(new Date(System.currentTimeMillis() + expire)) // 有效期//当前时间
                .compact();
        return jwt;
    }

    public static String generateJwtWithRole(String Name, String role) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("Name", Name); // 自定义：存储用户ID
        claims.put(ROLE_KEY, role);   // 核心：存储角色（权限判断依据）
        return generateJwt(claims);
    }


    public static Claims parseJWT(String jwt) {
        Claims claims = Jwts.parser()//解析
                .setSigningKey(signKey) // 验签（用相同密钥）
                .parseClaimsJws(jwt)
                .getBody();//自定义内容
        return claims;
    }


    public static String getRoleFromJwt(String jwt) {
        try {
            Claims claims = parseJWT(jwt);
            // 提取角色（如果载荷中没有role，返回null）
            return claims.get(ROLE_KEY, String.class);
        } catch (Exception e) {
            // 解析失败（令牌过期/格式错误/签名错误等）
            return null;
        }
    }

   public static boolean isJwtExpired(String jwt) {
       try {
           Claims claims = parseJWT(jwt);
           return claims.getExpiration().before(new Date());
       } catch (Exception e) {
           return true; // 解析失败视为过期
       }
   }
}