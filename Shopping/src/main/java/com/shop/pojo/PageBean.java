package com.shop.pojo;

import java.util.List;

public class PageBean {
    private Long total;
    private List<Food> rows;

    public PageBean() {
    }

    public PageBean(long total, List<Food> rows) {
        this.total = total;
        this.rows = rows;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<Food> getRows() {
        return rows;
    }

    public void setRows(List<Food> rows) {
        this.rows = rows;
    }
}
