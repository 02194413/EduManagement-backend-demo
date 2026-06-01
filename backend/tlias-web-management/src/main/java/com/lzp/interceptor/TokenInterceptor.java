package com.lzp.interceptor;

import com.lzp.utils.CurrentHolder;
import com.lzp.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径
//        String requestURI = request.getRequestURI();
        //2.判断是否为登录请求/login,如果是直接放行
//        if (requestURI.equals("/login")) {
//            log.info("登录请求,放行");
//
//            return  true;
//        }
        //3.获取token

        String token = request.getHeader("token");

        //4.判断token是否存在，如果不存在，响应401
        if (token == null|| token.isEmpty()) {
            log.info("令牌不存在");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //5.如果存在，解析校验令牌，失败响应401
        try {
            Claims claims=JwtUtils.parseJwt(token);
            Integer empId=Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("当前登录员工ID:{},将其存入ThreadLocal",empId);
        } catch (Exception e) {
            log.info("令牌非法");
            response.setStatus(401);
            return false;
        }

        //6.通过放行
        log.info("令牌通过");
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("afterCompletion......");
        CurrentHolder.remove();
    }
}
