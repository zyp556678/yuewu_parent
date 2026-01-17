package com.zrrd.gmall.item.service;

import java.util.Map;

public interface ItemService {
    //根据SkuId获取Sku详情（商品详情）
    Map<String,Object> getSkuById(Long skuId);
}
