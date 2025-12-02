package com.itzxy.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 改造后：支持管理端/用户端角色的JWT工具类（保留原有核心逻辑）
 */
public class JwtUtils { // 类名规范：首字母大写 UserJwtUtils

    // 1. 原有核心常量（保留）
    private static String signKey = "itzxy"; // 签名密钥（学习阶段暂用固定值）
    private static Long expire = 43200000L;    // 过期时间（12小时）

    // 2. 新增：角色相关常量（区分管理端/用户端）
    public static final String ROLE_KEY = "role";       // JWT中存储角色的key
    public static final String ROLE_ADMIN = "manager";    // 管理端角色
    public static final String ROLE_USER = "user";      // 用户端角色

    /**
     * 原有方法：通用生成JWT（保留，兼容原有调用）
     * @param claims 自定义载荷（可包含任意内容）
     * @return JWT令牌
     */
    public static String generateJwt(Map<String, Object> claims) {
        String jwt = Jwts.builder()
                .addClaims(claims)//自定义数据                      // 自定义载荷
                .signWith(SignatureAlgorithm.HS256, signKey) // 签名算法，密钥
                .setExpiration(new Date(System.currentTimeMillis() + expire)) // 有效期//当前时间
                .compact();
        return jwt;
    }

    /**
     * 新增：快捷生成「带角色」的JWT（适配权限区分，简化调用）
     * @param
     * @param role 角色（admin/user，使用上面的常量）
     * @return JWT令牌
     */
    public static String generateJwtWithRole(String Name, String role) {
        // 构建载荷：必含「角色」，可选加「用户ID」
        Map<String, Object> claims = new HashMap<>();
        claims.put("Name", Name); // 自定义：存储用户ID
        claims.put(ROLE_KEY, role);   // 核心：存储角色（权限判断依据）
        return generateJwt(claims);
    }

    /**
     * 原有方法：通用解析JWT（保留）
     * @param jwt JWT令牌
     * @return 载荷内容
     */
    public static Claims parseJWT(String jwt) {
        Claims claims = Jwts.parser()//解析
                .setSigningKey(signKey) // 验签（用相同密钥）
                .parseClaimsJws(jwt)
                .getBody();//自定义内容
        return claims;
    }

    /**
     * 新增：快捷从JWT提取角色（适配权限判断，简化Filter调用）
     * @param jwt JWT令牌
     * @return 角色（admin/user），解析失败返回null
     */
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

   /**
    * 新增：校验JWT是否过期（辅助权限判断）
    * @param jwt JWT令牌
    * @return true=未过期，false=已过期/解析失败
    */
   public static boolean isJwtExpired(String jwt) {
       try {
           Claims claims = parseJWT(jwt);
           return claims.getExpiration().before(new Date());
       } catch (Exception e) {
           return true; // 解析失败视为过期
       }
   }
}