package com.shop.smart_shop_qjx.mapper;

import com.shop.smart_shop_qjx.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT id, name, descp FROM category ORDER BY id DESC")
    List<Category> findAll();

    @Select("SELECT id, name, descp FROM category WHERE id = #{id}")
    Category findById(Integer id);

    @Insert("INSERT INTO category(name, descp) VALUES(#{name}, #{descp})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);

    @Update("UPDATE category SET name = #{name}, descp = #{descp} WHERE id = #{id}")
    int update(Category category);

    @Delete("DELETE FROM category WHERE id = #{id}")
    int deleteById(Integer id);

    @Select("SELECT id, name, descp FROM category WHERE name LIKE CONCAT('%', #{keyword}, '%') OR descp LIKE CONCAT('%', #{keyword}, '%') ORDER BY id DESC")
    List<Category> search(String keyword);
}