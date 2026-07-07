package com.shop.smart_shop_qjx.impl;

import com.shop.smart_shop_qjx.entity.Product;
import com.shop.smart_shop_qjx.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductMapper productMapper;

    public List<Product> getAll() {
        return productMapper.findAll();
    }
}
