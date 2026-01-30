package com.shop.Service.Impl;

import com.shop.Mapper.UserMapper;
import com.shop.Service.Userservise;
import com.shop.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserserviseImpl implements Userservise {
    @Autowired
    private UserMapper userMapper;
    @Override
    public User login(User user) {
        return userMapper.login(user);
    }

    @Override
    public void register(User user) {
        user.setCreateTime(new Date());
        userMapper.register(user);

    }

    @Override
    public List<User> seek(List<Integer> ids) {
        return userMapper.seek(ids);
    }

    @Override
    public void change(User user) {
        userMapper.change(user);
    }


    @Override
    public void removeByid(List<Integer> ids) {
        userMapper.removerByid(ids);
    }


}
