package com.shop.Controller;

import com.shop.Service.Userservise;
import com.shop.Utils.Jwt;
import com.shop.pojo.Result;
import com.shop.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
public class UserController {
    @Autowired
    private Userservise userservise;

    //注册
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        userservise.register(user);
        return Result.success();
    }

    //登录
    @PostMapping("/login")
    public Result login(@RequestBody User user){
        User users=userservise.login(user);
        if(users != null){
            Map<String,Object> calims= new HashMap<>();
            calims.put("id",users.getId());
            String jwt = Jwt.geyJwt(calims);
            return Result.success(jwt);
        }
        return  Result.error("NOT_LOGIN");
    }

    //退出
    @PostMapping("/logout")
    public Result logout() {
        System.out.println("退出成功");
        return Result.success();
    }

    //查询
    @GetMapping("/user/{ids}")
    public Result<List<User>> seek(@PathVariable List<Integer> ids){
         List<User> user= userservise.seek(ids);
        return Result.success(user);
    }

    //修改
    @PutMapping("/user")
    public Result change(@RequestBody User user){
        userservise.change(user);
        return Result.success();
    }

    //删除
    @DeleteMapping("/user/{ids}")
    public Result removeByid(@PathVariable List<Integer> ids){
        userservise.removeByid(ids);
        return Result.success();
    }

}
