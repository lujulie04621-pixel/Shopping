package com.shop.Mapper;

import com.shop.pojo.CarItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CarItemMapper {
    void additem(CarItem carItem);

    void removeByid(List<Integer> id);

    void updateItem(CarItem carItem);

    List<CarItem> seekByid(List<Integer> id);

    List<CarItem> seekAll();

    List<CarItem> querySelectedItems(Integer userId);

    void deleteSelectedItems(@Param("userId") Integer userId, @Param("ids") List<Long> ids);

    List<CarItem> selectIds(CarItem carItem);
}
