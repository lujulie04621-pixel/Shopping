package com.shop.pojo;

import java.util.Date;

public class Order {
    private Integer id;
    private Long userId;
    private Double totalAmount;
    private Double actualAmount;
    private Integer status;
    private Date createTime;
    private Date payTime;

    public Order() {
    }

    public Order(Integer id, Long userId, Double totalAmount, Double actualAmount, Integer status, Date createTime, Date payTime) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.actualAmount = actualAmount;
        this.status = status;
        this.createTime = createTime;
        this.payTime = payTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getActualAmount() {
        return actualAmount;
    }

    public void setActualAmount(Double actualAmount) {
        this.actualAmount = actualAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getPayTime() {
        return payTime;
    }

    public void setPayTime(Date payTime) {
        this.payTime = payTime;
    }
}
