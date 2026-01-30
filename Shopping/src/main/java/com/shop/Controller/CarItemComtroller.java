package com.shop.Controller;

import com.shop.Service.CarItemService;
import com.shop.pojo.CarItem;
import com.shop.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CarItemComtroller {
    @Autowired
    private CarItemService carItemService;

    @PostMapping("/caritem")
    public Result addItem(@RequestBody CarItem carItem){
        carItemService.addItem(carItem);
        return Result.success();
    }

    @DeleteMapping("/caritem/{id}")
    public Result removeItem(@PathVariable List<Integer> id){
        carItemService.removeItem(id);
        return Result.success();
    }

    @PutMapping("/caritem")
    public Result updateItem(@RequestBody CarItem carItem){
        carItemService.updateItem(carItem);
        return Result.success();
    }

    @GetMapping("/caritem/{id}")
    public Result<List<CarItem>> seekByid(@PathVariable List<Integer> id){
        List<CarItem> carItems= carItemService.seekByid(id);
        return Result.success(carItems);
    }

    @GetMapping("/caritems")
    public Result<List<CarItem>> seekAll(){
        List<CarItem> carItems= carItemService.seekAll();
        return Result.success(carItems);
    }
}
