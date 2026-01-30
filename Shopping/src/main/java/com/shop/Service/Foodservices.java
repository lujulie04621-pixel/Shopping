package com.shop.Service;

import com.shop.pojo.Food;
import com.shop.pojo.PageBean;

import java.util.List;

public interface Foodservices {
    List<Food> foodget(List<Integer> id);

    PageBean page(Integer pageNum, Integer pageSize);

    List<Food> seekByname(Food food);
}
