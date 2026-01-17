package com.zrrd.gmall.product.fegin;

import com.alibaba.fastjson.JSONObject;
import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.model.product.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@FeignClient("service-product")
public interface ProductFeginClient {

    //发起获取Sku基本信息请求
    @GetMapping("/api/product/inner/getSkuInfo/{skuId}")
    public SkuInfo getSkuInfo(@PathVariable("skuId") Long skuId);

    //根据3级分类Id获取分类数据
    @GetMapping("/api/product/inner/getBaseCategoryView/{category3Id}")
    public BaseCategoryView getBaseCategoryView(@PathVariable("category3Id") Long category3Id);

    //获取Sku最新价格
    @GetMapping("/api/product/inner/getSkuPrice/{skuId}")
    public BigDecimal getSkuPrice(@PathVariable("skuId") Long skuId);

    //根据SkuId和SpuId查询出sku对应的spu的销售属性以及属性值以及标记当前sku所选中的销售属性
    @GetMapping("/api/product/inner/getSkuSaleAttrListBySkuId/{skuId}/{spuId}")
    public List<SpuSaleAttr> getSkuSaleAttrListBySkuId(@PathVariable("skuId") Long skuId,
                                                       @PathVariable("spuId") Long spuId);

    //根据Spuid获取前端需要的切换商品的数据
    @GetMapping("/api/product/inner/getSkuValueIdsMap/{spuId}")
    public Map getSkuValueIdsMap(@PathVariable("spuId") Long spuId);

    //获取全部分类数据的json集合（层级）
    @GetMapping("/api/product/inner/getBaseCategoryList")
    public Result<List<JSONObject>> getBaseCategoryList();


    //根据品牌id获取商品的品牌
    @GetMapping("/api/product/inner/getTrademark/{tmId}")
    public BaseTrademark getTrademark(@PathVariable("tmId") Long tmId);

    //根据skuid获取对应的平台属性以及属性值
    @GetMapping("/api/product/inner/getAttrList/{skuId}")
    public List<BaseAttrInfo> getAttrList(@PathVariable("skuId") Long skuId);
}
