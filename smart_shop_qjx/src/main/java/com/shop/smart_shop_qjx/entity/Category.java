package com.shop.smart_shop_qjx.entity;

import lombok.Data;

@Data
public class Category {
    private Integer id;
    private String name;
    private String descp;
    private Integer productCount;  // 必须存在，用于展示
}