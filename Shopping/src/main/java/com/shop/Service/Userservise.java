package com.shop.Service;

import com.shop.pojo.User;

import java.util.List;

public interface Userservise {
    User login(User user);

    void register(User user);

    List<User> seek(List<Integer> ids);

    void change(User user);

    void removeByid(List<Integer> ids);
}
