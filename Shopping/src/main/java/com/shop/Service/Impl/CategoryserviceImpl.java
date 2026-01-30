package com.shop.Service.Impl;

import com.shop.Mapper.CategoryMapper;
import com.shop.Mapper.FoodMapper;
import com.shop.Service.Categoryservice;
import com.shop.pojo.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryserviceImpl implements Categoryservice {
    @Autowired
    private CategoryMapper categoryMapper;
    @Autowired
    private FoodMapper foodMapper;

    @Override
    public void addCategory(Category category) {
        categoryMapper.addCategory(category);
    }

    @Transactional
    @Override
    public void removeCategory(List<Integer> id) {
        //判断种类中是否有商品
        List<Category> items = categoryMapper.seekByid(id);
        //没有则删不了，有就可以删
        if(items == null || items.isEmpty()){
            throw new RuntimeException("没有该分类！");
        }
        //判断foods和category的category_id
        Integer count = foodMapper.countCategoryByid(id);
        //在foods中有的，则无法删除，没有则可以删
        if(count != null && count > 0){
            throw new RuntimeException("该分类下有商品，无法删除！");
        }
        categoryMapper.removeCategory(id);
    }

    @Override
    public List<Category> seekByid(List<Integer> id) {
        return categoryMapper.seekByid(id);
    }

    @Override
    public void updateCategory(Category category) {
        categoryMapper.updateCategory(category);
    }

    @Override
    public List<Category> getAll() {
        return categoryMapper.getAll();
    }


}
