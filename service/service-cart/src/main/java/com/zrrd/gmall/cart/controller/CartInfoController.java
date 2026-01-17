package com.zrrd.gmall.cart.controller;

import com.zrrd.gmall.cart.service.CartInfoService;
import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.common.util.AuthContextHolder;
import com.zrrd.gmall.model.cart.CartInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartInfoController {

    @Autowired
    private CartInfoService cartInfoService;

    //添加购物车
    @PostMapping("/addToCart/{skuId}/{skuNum}")
    public Result addToCart(@PathVariable("skuId") Long skuId,
                            @PathVariable("skuNum") Integer skuNum,
                            HttpServletRequest request) {
        //通过工具类获取请求头中传递过来的用户ID
        String userId = AuthContextHolder.getUserId(request);
        System.out.println("收到用户ID===>" + userId);
        if (StringUtils.isEmpty(userId)) {
            userId = AuthContextHolder.getUserTempId(request);
            System.out.println("收到临时用户ID===>" + userId);
        }
        //执行业务层的添加购物车
        cartInfoService.addToCart(skuId, userId, skuNum);
        //返回结果
        return Result.ok();

    }

    //查询购物车
    @GetMapping("/cartList")
    public Result cartList(HttpServletRequest request) {
        //获取登录用户ID
        String userId = AuthContextHolder.getUserId(request);
        //获取临时用户ID
        String userTempId = AuthContextHolder.getUserTempId(request);
        System.out.println("登录用户ID===>"+userId);
        System.out.println("临时用户ID===>"+userTempId);
        //执行业务层查询
        List<CartInfo> cartList = cartInfoService.getCartList(userId, userTempId);
        //返回结果
        return Result.ok(cartList);
    }

    //更新购物车选中状态
    @GetMapping("/checkCart/{skuId}/{isChecked}")
    public Result checkCart(@PathVariable("skuId") Long skuId,
                            @PathVariable("isChecked") Integer isChecked,
                            HttpServletRequest request){
        System.out.println("收到更新状态请求====>"+skuId);
        //获取用户ID
        String userId = AuthContextHolder.getUserId(request);
        if(StringUtils.isEmpty(userId)){
            userId = AuthContextHolder.getUserTempId(request);
        }
        //调用业务层方法
        cartInfoService.checkCart(userId,isChecked,skuId);
        return Result.ok();
    }

    //删除购物车中指定商品
    @DeleteMapping("/deleteCart/{skuId}")
    public Result deleteCart(@PathVariable("skuId") Long skuId,HttpServletRequest request){
        //获取用户ID
        String userId = AuthContextHolder.getUserId(request);
        if(StringUtils.isEmpty(userId)){
            userId = AuthContextHolder.getUserTempId(request);
        }
        //调用业务层方法
        cartInfoService.deleteCartInfo(userId,skuId);
        //返回结果
        return Result.ok();
    }

    //查询用户选中的购物车数据
    @GetMapping("/getCartCheckedList/{userId}")
    public List<CartInfo> getCartCheckedList(@PathVariable("userId") String userId){
        return cartInfoService.getCartCheckedList(userId);
    }

    //更新最新价格
    @GetMapping("/loadCartCache/{userId}")
    public Result loadCartCache(@PathVariable("userId") String userId){
        cartInfoService.loadCartCache(userId);
        return Result.ok();
    }
}
