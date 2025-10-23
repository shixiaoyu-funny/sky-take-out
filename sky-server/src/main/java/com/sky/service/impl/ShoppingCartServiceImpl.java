package com.sky.service.impl;

import com.sky.context.GetBasedInfo;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.service.ShoppingCartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class ShoppingCartServiceImpl implements ShoppingCartService {
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;

    /**
     * 添加购物车
     * @param shoppingCartDTO
     */
    @Override
    public void addShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        if(shoppingCartDTO.getDishFlavor()==null){
            shoppingCartDTO.setDishFlavor("");
        }
        shoppingCartMapper.addShoppingCart(shoppingCartDTO);
    }

    /**
     * 查看购物车
     * @return
     */
    @Override
    public List<ShoppingCart> selectShoppingCarts() {
        return shoppingCartMapper.selectShoppingCarts(GetBasedInfo.getCurrentId());
    }

    /**
     * 删除一个商品
     * @param shoppingCartDTO
     */
    @Transactional
    @Override
    public void deleteShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        shoppingCartDTO.setUserId(GetBasedInfo.getCurrentId());
        //获取需要删除商品的信息
        ShoppingCart targetShoppingCart = shoppingCartMapper.getTargetShoppingCart(shoppingCartDTO);
        //查询时机不同，需要给number-1
        int number = targetShoppingCart.getNumber()-1;
        //根据number判断是否需要删除卡片
        if(number==0){
            shoppingCartMapper.deleteShoppingCart(shoppingCartDTO);
        }
        else{
            shoppingCartMapper.subShoppingCart(shoppingCartDTO);
        }
    }

    /**
     * 清空购物车
     */
    @Override
    public void cleanShoppingCart() {
        Long userId = GetBasedInfo.getCurrentId();
        shoppingCartMapper.cleanShoppingCart(userId);
    }
}
