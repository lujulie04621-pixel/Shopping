package com.shop.Service.Impl;

import com.shop.Mapper.CarItemMapper;
import com.shop.Mapper.FoodMapper;
import com.shop.Mapper.OrderMapper;
import com.shop.Service.Orderservices;
import com.shop.pojo.CarItem;
import com.shop.pojo.Food;
import com.shop.pojo.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class OrderservicesImpl implements Orderservices {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private CarItemMapper carItemMapper;
    @Autowired
    private FoodMapper foodMapper;

    @Override
    public void addOrder(Order order) {
        order.setCreateTime(new Date());
        orderMapper.addOrder(order);
    }

    @Override
    public void removeByid(List<Integer> id) {
        orderMapper.removeByid(id);
    }

    @Override
    public void update(Order order) {
        orderMapper.update(order);
    }

    @Override
    public List<Order> seekById(List<Integer> id) {
        return orderMapper.seekById(id);
    }


    @Transactional
    public void createOrder(Integer userId) {
        List<CarItem> selectedItems = carItemMapper.querySelectedItems(userId);
        if(selectedItems == null || selectedItems.isEmpty()){
            throw new RuntimeException("购物车中没有选中的商品，无法下单！");
        }

        double totalPrice = 0;
        List<Long> carItemIds = new ArrayList<>();

        for (CarItem carItem : selectedItems){
            Integer foodId = carItem.getFoodId();
            List<Integer> foodidList = new ArrayList<>();
            foodidList.add(foodId);

            Food food = foodMapper.foodget(foodidList).get(0);

            if(food == null){
                throw new RuntimeException("商品 [ID:" + carItem.getFoodId() + "] 已下架");
            }
            if(food.getStock()< carItem.getQuantity()){
                throw new RuntimeException("商品 [ID:" + carItem.getFoodId() + "] 库存不足");
            }

            totalPrice = food.getPrice() * carItem.getQuantity() + totalPrice;
            foodMapper.updateStock(foodId, carItem.getQuantity());
            carItemIds.add(carItem.getId());
        }

        Order order = new Order();
        order.setUserId(Long.valueOf(userId));//Long.valueOf(userId)将userId转为Long类型
        order.setTotalAmount(totalPrice);
        order.setActualAmount(totalPrice);
        order.setStatus(1);
        order.setCreateTime(new Date());
        orderMapper.addOrder(order);

        carItemMapper.deleteSelectedItems(userId, carItemIds);
    }
}
