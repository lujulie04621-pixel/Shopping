package com.shop.Service;

import com.shop.pojo.CarItem;

import java.util.List;

public interface CarItemService {
    void addItem(CarItem carItem);

    void removeItem(List<Integer> id);

    void updateItem(CarItem carItem);

    List<CarItem> seekByid(List<Integer> id);

    List<CarItem> seekAll();
}
