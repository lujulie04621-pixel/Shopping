package com.shop.Exctption;

import com.shop.pojo.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TotalException {
    private static final Logger log = LoggerFactory.getLogger(TotalException.class);

    @ExceptionHandler(RuntimeException.class)
    public Result re (RuntimeException e){
        log.error("业务异常告警: {}", e.getMessage());
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result ex (Exception e){
        log.error("系统运行崩溃!! 详情: ", e);
        return Result.error(500, "服务器开小差了，请稍后再试");
    }
}
