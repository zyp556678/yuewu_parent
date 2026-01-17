package com.zrrd.gmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zrrd.gmall.model.product.BaseAttrInfo;
import com.zrrd.gmall.model.product.BaseAttrValue;

import java.util.List;


public interface BaseAttrService {

    //根据分类ID获取平台属性列表
    List<BaseAttrInfo> getAttrInfoList(Long category1Id,Long category2Id,Long category3Id);

    //添加平台属性
    void saveAttrInfo(BaseAttrInfo baseAttrInfo);

    //根据属性id获取属性值
    List<BaseAttrValue> getAttrInfo(Long attrId);
}
