package com.shop.Service;

import com.shop.pojo.Order;

import java.util.List;

public interface Orderservices {
    void addOrder(Order order);

    void removeByid(List<Integer> id);

    void update(Order order);

    List<Order> seekById(List<Integer> id);

    void createOrder(Integer userid);
}
