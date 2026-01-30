package com.shop.Service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.shop.Mapper.CarItemMapper;
import com.shop.Mapper.CategoryMapper;
import com.shop.Mapper.FoodMapper;
import com.shop.Service.Foodservices;
import com.shop.pojo.Category;
import com.shop.pojo.Food;
import com.shop.pojo.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class FoodservicesImpl implements Foodservices {
    @Autowired
    private FoodMapper foodMapper;
    @Autowired
    private CategoryMapper categoryMapper;


    @Override
    public List<Food> foodget(List<Integer> id) {
        return foodMapper.foodget(id);
    }

    //用pageHelper分页
    @Override
    public PageBean page(Integer pageNum, Integer pageSize){
        PageHelper.startPage(pageNum,pageSize);
        List<Food> foodList = foodMapper.page(pageNum, pageSize);
        Page<Food> p = (Page<Food>) foodList;
        PageBean pageBean = new PageBean(p.getTotal(), foodList);
        return pageBean;
    }

    @Override
    public List<Food> seekByname(Food food) {
        if (food.getName() == null || food.getName().trim().isEmpty()) {
            throw new RuntimeException("您输入的字段有误！");
        }
        return foodMapper.seekByname(food);
    }

}
