package com.zrrd.gmall.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zrrd.gmall.model.user.UserInfo;

public interface UserService extends IService<UserInfo> {

    //登录
    UserInfo login(UserInfo userInfo);
}
