package com.shop.Mapper;

import com.shop.pojo.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    void addCategory(Category category);

    void removeCategory(List<Integer> id);

    List<Category> seekByid(List<Integer> id);

    void updateCategory(Category category);

    List<Category> getAll();
}