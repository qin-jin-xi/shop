package com.shop.smart_shop_qjx.mapper;

import com.shop.smart_shop_qjx.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {

    /**
     * 查询所有商品（按ID降序）
     */
    @Select("SELECT id, name, photo_url AS photoUrl, price, descp, release_date AS releaseDate, cat_id AS catId " +
            "FROM product ORDER BY id DESC")
    List<Product> findAll();

    /**
     * 按关键词模糊搜索（名称或描述）
     */
    @Select("SELECT id, name, photo_url AS photoUrl, price, descp, release_date AS releaseDate, cat_id AS catId " +
            "FROM product WHERE name LIKE CONCAT('%', #{keyword}, '%') OR descp LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY id DESC")
    List<Product> search(String keyword);

    /**
     * 动态条件查询：支持关键词（名称/描述）和分类ID筛选，可单独或组合使用
     */
    @Select("<script> " +
            "SELECT id, name, photo_url AS photoUrl, price, descp, release_date AS releaseDate, cat_id AS catId " +
            "FROM product " +
            "<where> " +
            "  <if test='keyword != null and keyword != \"\"'> " +
            "    AND (name LIKE CONCAT('%', #{keyword}, '%') OR descp LIKE CONCAT('%', #{keyword}, '%')) " +
            "  </if> " +
            "  <if test='catId != null and catId != 0'> " +
            "    AND cat_id = #{catId} " +
            "  </if> " +
            "</where> " +
            "ORDER BY id DESC " +
            "</script>")
    List<Product> findByCondition(@Param("keyword") String keyword, @Param("catId") Integer catId);

    /**
     * 根据ID查询单个商品
     */
    @Select("SELECT id, name, photo_url AS photoUrl, price, descp, release_date AS releaseDate, cat_id AS catId " +
            "FROM product WHERE id = #{id}")
    Product findById(Integer id);

    /**
     * 新增商品
     */
    @Insert("INSERT INTO product(name, photo_url, price, descp, release_date, cat_id) " +
            "VALUES(#{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    /**
     * 更新商品（全字段更新）
     */
    @Update("UPDATE product SET name = #{name}, photo_url = #{photoUrl}, price = #{price}, " +
            "descp = #{descp}, release_date = #{releaseDate}, cat_id = #{catId} WHERE id = #{id}")
    int update(Product product);

    /**
     * 删除商品（物理删除）
     */
    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Integer id);
}