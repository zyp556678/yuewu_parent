package com.zrrd.gmall.list.service;

import com.zrrd.gmall.model.list.SearchParam;
import com.zrrd.gmall.model.list.SearchResponseVo;

import java.io.IOException;

public interface SearchService {
    //上架商品
    void upperGoods(Long skuId);

    //下架商品
    void lowerGoods(Long skuId);

    //更新热度
    void incrHotScore(Long skuId);

    //搜索商品
    SearchResponseVo search(SearchParam searchParam) throws IOException;
}
