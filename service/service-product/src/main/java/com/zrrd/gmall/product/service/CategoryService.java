package com.zrrd.gmall.product.service;

import com.zrrd.gmall.model.product.BaseCategory1;
import com.zrrd.gmall.model.product.BaseCategory2;
import com.zrrd.gmall.model.product.BaseCategory3;

import java.util.List;

public interface CategoryService {

    //获取一级分类
    List<BaseCategory1> getCategory1();

    //获取二级分类
    List<BaseCategory2> getCategory2(Long categoery1Id);

    //获取三级分类
    List<BaseCategory3> getCategory3(Long categoery2Id);
}
