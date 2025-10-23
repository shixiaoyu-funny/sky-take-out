package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {
    /**
     * 添加购物车
     * @param shoppingCartDTO
     */
    @AutoFill(value= OperationType.INSERT)
    void addShoppingCart(ShoppingCartDTO shoppingCartDTO);

    /**
     * 查询购物车
     * @param userId
     * @return
     */
    List<ShoppingCart> selectShoppingCarts(Long userId);

    /**
     * 删除购物车指定卡片
     * @param shoppingCartDTO
     */
    void deleteShoppingCart(ShoppingCartDTO shoppingCartDTO);

    /**
     * 获取指定购物车卡片信息
     * @param shoppingCartDTO
     */
    ShoppingCart getTargetShoppingCart(ShoppingCartDTO shoppingCartDTO);

    /**
     * 商品-1
     * @param shoppingCartDTO
     */
    void subShoppingCart(ShoppingCartDTO shoppingCartDTO);

    /**
     * 清空购物车
     * @param userId
     */
    void cleanShoppingCart(Long userId);
}
