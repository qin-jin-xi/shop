package com.shop.smart_shop_qjx.controller;

import com.shop.smart_shop_qjx.entity.Product;
import com.shop.smart_shop_qjx.mapper.CategoryMapper;
import com.shop.smart_shop_qjx.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;

    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/src/main/resources/static/images/";

    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(value = "keyword", required = false) String keyword,
                       @RequestParam(value = "catId", required = false) Integer catId) {
        model.addAttribute("categories", categoryMapper.findAll());
        List<Product> productList = productMapper.findByCondition(keyword, catId);
        model.addAttribute("productlist", productList);
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCatId", catId);
        return "product/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("catList", categoryMapper.findAll());
        return "product/add";
    }

    @PostMapping("/save")
    public String save(Product product,
                       @RequestParam(value = "photoFile", required = false) MultipartFile file) {
        try {
            // 处理图片上传
            String photoUrl = uploadFile(file);
            if (photoUrl != null) {
                product.setPhotoUrl(photoUrl);
            }
            if (product.getReleaseDate() == null) {
                product.setReleaseDate(new Date());
            }
            productMapper.insert(product);
            log.info("新增商品成功，ID={}", product.getId());
        } catch (Exception e) {
            log.error("新增商品失败：", e);
            // 即使失败也跳转列表页，但可以添加错误信息（暂略）
        }
        return "redirect:/product/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        Product product = productMapper.findById(id);
        model.addAttribute("product", product);
        model.addAttribute("catList", categoryMapper.findAll());
        return "product/add";
    }

    @PostMapping("/update")
    public String update(Product product,
                         @RequestParam(value = "photoFile", required = false) MultipartFile file) {
        try {
            // 如果上传了新图片
            if (file != null && !file.isEmpty()) {
                String photoUrl = uploadFile(file);
                if (photoUrl != null) {
                    product.setPhotoUrl(photoUrl);
                }
            } else {
                // 没有上传新图片，保留原有图片（如果前端没有传photoUrl，从数据库查）
                if (product.getPhotoUrl() == null || product.getPhotoUrl().isEmpty()) {
                    Product old = productMapper.findById(product.getId());
                    product.setPhotoUrl(old.getPhotoUrl());
                }
            }
            if (product.getReleaseDate() == null) {
                Product old = productMapper.findById(product.getId());
                product.setReleaseDate(old.getReleaseDate());
            }
            productMapper.update(product);
            log.info("更新商品成功，ID={}", product.getId());
        } catch (Exception e) {
            log.error("更新商品失败：", e);
        }
        return "redirect:/product/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        productMapper.deleteById(id);
        return "redirect:/product/list";
    }

    /**
     * 文件上传工具方法，返回可访问的URL路径，失败返回null
     */
    private String uploadFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        try {
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename != null && originalFilename.contains(".") ?
                    originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
            String newFileName = UUID.randomUUID().toString() + suffix;
            File dest = new File(UPLOAD_DIR + newFileName);
            file.transferTo(dest);
            log.info("图片上传成功：{}", dest.getAbsolutePath());
            return "/images/" + newFileName;
        } catch (IOException e) {
            log.error("图片上传失败：", e);
            return null;
        }
    }
}