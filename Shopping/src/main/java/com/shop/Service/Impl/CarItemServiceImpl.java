package com.shop.Service.Impl;

import com.shop.Mapper.CarItemMapper;
import com.shop.Service.CarItemService;
import com.shop.pojo.CarItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CarItemServiceImpl implements CarItemService {
    @Autowired
    private CarItemMapper carItemMapper;

    @Override
    public void addItem(CarItem carItem) {
        //通过userid和foodid查询并放入集合中
        List<CarItem> items = carItemMapper.selectIds(carItem);
        //用stream流过滤判断是否有相同的userid和foodid
        CarItem oredElse = items.stream().filter(s -> s.getUserId().equals(carItem.getUserId())
                        && s.getFoodId().equals(carItem.getFoodId())).findFirst()
                .orElse(null);
        //存在则添加数量
        if(oredElse !=null){
            oredElse.setQuantity(oredElse.getQuantity() +carItem.getQuantity());
            carItemMapper.updateItem(oredElse);
        }
       else{//不存在则新增
        carItem.setSelected(true);
        carItemMapper.additem(carItem);
        }

    }

    @Override
    public void removeItem(List<Integer> id) {
        List<CarItem> items = carItemMapper.seekByid(id);
        if (items == null || items.isEmpty()) {
            throw new RuntimeException("购物车已经是空的，或者商品不存在！");
        }
        carItemMapper.removeByid(id);
    }

    @Override
    public void updateItem(CarItem carItem) {
        carItemMapper.updateItem(carItem);
    }

    @Override
    public List<CarItem> seekByid(List<Integer> id) {
        return carItemMapper.seekByid(id);
    }

    @Override
    public List<CarItem> seekAll() {
        return carItemMapper.seekAll();
    }
}
