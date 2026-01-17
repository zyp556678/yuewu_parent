package com.zrrd.gmall.cart.service;

import com.zrrd.gmall.model.cart.CartInfo;

public interface CartAsyncService {

    //更新购物车
    void updateCartInfo(CartInfo cartInfo);

    //添加购物车
    void saveCartInfo(CartInfo cartInfo);

    //删除购物车
    void deleteCartInfo(String userId);

    //更新选中状态
    void checkCart(String userId,Integer isChecked,Long skuId);

    //删除指定商品
    void deleteCartInfo(String userId,Long skuId);
}
