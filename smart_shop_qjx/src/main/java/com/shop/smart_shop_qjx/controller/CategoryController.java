package com.shop.smart_shop_qjx.controller;

import com.shop.smart_shop_qjx.entity.Category;
import com.shop.smart_shop_qjx.mapper.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryMapper categoryMapper;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Category> categoryList;
        if (keyword != null && !keyword.trim().isEmpty()) {
            categoryList = categoryMapper.search(keyword.trim());
            model.addAttribute("keyword", keyword);
        } else {
            categoryList = categoryMapper.findAll();
        }
        model.addAttribute("catlist", categoryList);
        return "category/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("category", new Category());
        return "category/add";
    }

    @PostMapping("/save")
    public String save(Category category) {
        categoryMapper.insert(category);
        return "redirect:/category/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        Category category = categoryMapper.findById(id);
        model.addAttribute("category", category);
        return "category/add";
    }

    @PostMapping("/update")
    public String update(Category category) {
        categoryMapper.update(category);
        return "redirect:/category/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        categoryMapper.deleteById(id);
        return "redirect:/category/list";
    }
}