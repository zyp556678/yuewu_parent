package com.zrrd.gmall.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zrrd.gmall.model.user.UserAddress;
import com.zrrd.gmall.user.service.UserAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user/inner")
public class UserController {

    @Autowired
    private UserAddressService userAddressService;

    //获取用户地址
    @GetMapping("/findUserAddressByUserId/{userId}")
    public List<UserAddress> findUserAddressByUserId(@PathVariable("userId") String userId){
        QueryWrapper<UserAddress> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id",userId);
        //执行查询
        List<UserAddress> addressList = userAddressService.list(wrapper);
        //返回结果
        return addressList;
    }
}
