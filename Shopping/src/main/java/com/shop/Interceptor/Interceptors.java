package com.shop.Interceptor;

import com.alibaba.fastjson.JSONObject;
import com.shop.Utils.Jwt;
import com.shop.pojo.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class Interceptors implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        if(uri.contains("login") || uri.contains("register")){
            return true;
        }
        String jwt = request.getHeader("token");
        if (jwt == null || jwt.isEmpty()) {
            response.setContentType("application/json;charset=utf-8");
            Result<Object> error = Result.error("NOT_LOGIN");
            response.getWriter().write(JSONObject.toJSONString(error));
            return false;
        }
        try{
            Jwt.parseJwt(jwt);
        }catch (Exception e ){
            e.printStackTrace();
            Result<Object> error = Result.error("NOT_LOGIN");
            String notLigin = JSONObject.toJSONString(error);
            response.getWriter().write(notLigin);
            return false;
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
