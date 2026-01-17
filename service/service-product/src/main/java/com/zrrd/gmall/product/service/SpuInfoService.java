package com.zrrd.gmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zrrd.gmall.model.product.BaseCategoryView;
import com.zrrd.gmall.model.product.BaseSaleAttr;
import com.zrrd.gmall.model.product.SpuInfo;

import java.util.List;

public interface SpuInfoService extends IService<SpuInfo> {

    //获取基本销售属性列表
    List<BaseSaleAttr> getBaseSaleAttrList();

    //保存Spu
    void saveSupInfo(SpuInfo spuInfo);


}
