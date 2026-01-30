package com.shop.Mapper;

import com.shop.pojo.Order;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {
    void addOrder(Order order);

    void removeByid(List<Integer> id);

    void update(Order order);

    List<Order> seekById(List<Integer> id);
}
