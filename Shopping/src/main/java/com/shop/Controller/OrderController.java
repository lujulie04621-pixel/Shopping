package com.shop.Controller;

import com.shop.Service.Orderservices;
import com.shop.pojo.Order;
import com.shop.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class OrderController{
    @Autowired
    private Orderservices orderservices;

    @PostMapping("/order")
    public Result addOrder(@RequestBody Order order){
        orderservices.addOrder(order);
        return Result.success();
    }
    @DeleteMapping("order/{id}")
    public Result removeByid(@PathVariable List<Integer> id){
        orderservices.removeByid(id);
        return Result.success();
    }
    @PutMapping("/order")
    public Result Update(@RequestBody Order order){
        orderservices.update(order);
        return Result.success();
    }
    @GetMapping("/order/{id}")
    public Result<List<Order>> seekById(@PathVariable List< Integer>  id){
        List<Order> orders= orderservices.seekById(id);
        return Result.success(orders);
    }

    //创建订单
    @PostMapping("/orders/{userid}")
    public Result createOrder(@PathVariable Integer userid){
        orderservices.createOrder(userid);
        return Result.success();
    }
}
