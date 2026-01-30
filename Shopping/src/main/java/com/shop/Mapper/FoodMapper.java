package com.shop.Mapper;

import com.shop.pojo.Food;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

import java.util.List;

@Mapper
public interface FoodMapper {
    List<Food> foodget(List<Integer> id);

    //用pageHelper分页
    @Select("select * from foods")
    List<Food> page(Integer pageNum, Integer pageSize);

    List<Food> seekByname(Food food);

    // 使用 @Param 注解，确保 XML 中的 #{id} 能匹配到 foodId
    void updateStock(@Param("id") Integer foodId, @Param("quantity") Integer quantity);

    Integer countCategoryByid(List< Integer> categoryId);
}
