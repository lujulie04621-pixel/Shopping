package com.shop.pojo;

public class Category {
    private Integer id;           // 对应数据库中的 id 字段
    private String name;          // 对应数据库中的 name 字段
    private String description;   // 对应数据库中的 description 字段
    private Integer sortOrder;

    public Category() {
    }

    public Category(Integer id, String name, String description, Integer sortOrder) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sortOrder = sortOrder;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }
}
