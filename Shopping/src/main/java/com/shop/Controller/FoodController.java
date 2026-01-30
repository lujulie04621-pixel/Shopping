package com.shop.Controller;

import com.shop.Service.Foodservices;
import com.shop.Service.Impl.FoodservicesImpl;
import com.shop.pojo.Food;
import com.shop.pojo.PageBean;
import com.shop.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class FoodController {


    @Autowired
    private Foodservices foodservices;

    //按id批量查询
    @GetMapping("/foods/{id}")
    public Result<List<Food>> foodsget(@PathVariable List<Integer> id){
        List<Food> foods=foodservices.foodget(id);
        return Result.success(foods);
    }

    //按名字模糊查询
    @GetMapping("/food")
    public Result<List<Food>> seekByname(@RequestBody Food food){
        List<Food> foods = foodservices.seekByname(food);
        return Result.success(foods);
    }


    //分页
    @GetMapping("/foods")
    public Result page(@RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "5") Integer pageSize){
        PageBean pageBean=foodservices.page(pageNum,pageSize);
        return Result.success(pageBean);
    }
}
