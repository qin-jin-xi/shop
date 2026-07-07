package com.shop.smart_shop_qjx;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
@MapperScan("com.shop.smart_shop_qjx.mapper")
public class SmartShopQjxApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartShopQjxApplication.class, args);
    }
}
