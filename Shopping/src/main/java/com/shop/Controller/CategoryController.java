package com.shop.Controller;

import com.shop.Service.Categoryservice;
import com.shop.pojo.Category;
import com.shop.pojo.Result;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin
@RestController
public class CategoryController {
    @Autowired
    private Categoryservice categoryservice;

    @PostMapping("/category")
    public Result addCategory(@RequestBody Category  category){
        categoryservice.addCategory(category);
        return Result.success();
    }

    @DeleteMapping("/category/{id}")
    public Result removeCategory(@PathVariable List<Integer> id){
        categoryservice.removeCategory(id);
        return Result.success();
    }

    @GetMapping("/category/{id}")
    public Result<List<Category>> seekByid(@PathVariable List<Integer> id){
        List<Category> categorys= categoryservice.seekByid(id);
        return Result.success(categorys);
    }

    @PutMapping("/category")
    public Result updateCategory(@RequestBody Category  category){
        categoryservice.updateCategory(category);
        return Result.success();
    }

    @GetMapping("/category/all")
    public Result<List<Category>> getAll(){
        List<Category> categorys= categoryservice.getAll();
        return Result.success(categorys);
    }
}
