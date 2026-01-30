package com.shop.Mapper;

import com.shop.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper{
    /*@Select("select * from user where username=#{username} and password=#{password}")*/
    User login(User user);

    void register(User user);

    List<User> seek(List<Integer> ids);

    void change(User user);

    void removerByid(List<Integer> ids);
}
