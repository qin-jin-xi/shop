package com.shop.smart_shop_qjx.mapper;

import com.shop.smart_shop_qjx.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface UserMapper {
    @Select("select * from t_user where username = #{username}")
    User selectUserByName(@Param("username") String username);

    @Select("select r.role from t_role r left join t_user_role ur on r.id = ur.role_id where ur.user_id = #{userId}")
    List<String> getUserRoles(@Param("userId") Integer userId);
}

