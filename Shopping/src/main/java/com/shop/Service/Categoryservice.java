package com.shop.Service;


import com.shop.pojo.Category;

import java.util.List;

public interface Categoryservice {
    void addCategory(Category category);

    void removeCategory(List<Integer> id);

    List<Category> seekByid(List<Integer> id);

    void updateCategory(Category category);

    List<Category> getAll();
}
