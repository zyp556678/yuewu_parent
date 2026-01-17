package com.zrrd.gmall.product.api;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.model.product.*;
import com.zrrd.gmall.product.mapper.SkuImageMapper;
import com.zrrd.gmall.product.service.BaseTradeMarkService;
import com.zrrd.gmall.product.service.SkuInfoService;
import io.netty.handler.codec.json.JsonObjectDecoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product/inner")
public class SkuApiController {

    @Autowired
    private SkuInfoService skuInfoService;
    @Autowired
    private SkuImageMapper skuImageMapper;
    @Autowired
    private BaseTradeMarkService baseTradeMarkService;

    //根据SkuId获取Sku信息
    @GetMapping("/getSkuInfo/{skuId}")
    public SkuInfo getSkuInfo(@PathVariable("skuId") Long skuId) throws InterruptedException {
        return skuInfoService.getSkuInfo(skuId);
    }


    //根据3级分类Id获取分类数据
    @GetMapping("/getBaseCategoryView/{category3Id}")
    public BaseCategoryView getBaseCategoryView(@PathVariable("category3Id") Long category3Id){
        return skuInfoService.getBaseCategoryViewById(category3Id);
    }

    //获取Sku最新价格
    @GetMapping("/getSkuPrice/{skuId}")
    public BigDecimal getSkuPrice(@PathVariable("skuId") Long skuId){
        return skuInfoService.getSkuPrice(skuId);
    }

    //根据SkuId和SpuId查询出sku对应的spu的销售属性以及属性值以及标记当前sku所选中的销售属性
    @GetMapping("/getSkuSaleAttrListBySkuId/{skuId}/{spuId}")
    public List<SpuSaleAttr> getSkuSaleAttrListBySkuId(@PathVariable("skuId") Long skuId,
                                                       @PathVariable("spuId") Long spuId){
        return skuInfoService.getSpuSaleAttrListBySkuId(skuId,spuId);
    }

    //根据Spuid获取前端需要的切换商品的数据
    @GetMapping("/getSkuValueIdsMap/{spuId}")
    public Map getSkuValueIdsMap(@PathVariable("spuId") Long spuId){
        return skuInfoService.getSaleAttrValueBySku(spuId);
    }

    //获取全部分类数据的json集合（层级）
    @GetMapping("/getBaseCategoryList")
    public Result<List<JSONObject>> getBaseCategoryList(){
        return Result.ok(skuInfoService.getBaseCategoryList());
    }

    //根据品牌id获取商品的品牌
    @GetMapping("/getTrademark/{tmId}")
    public BaseTrademark getTrademark(@PathVariable("tmId") Long tmId){
        return baseTradeMarkService.getById(tmId);
    }

    //根据skuid获取对应的平台属性以及属性值
    @GetMapping("/getAttrList/{skuId}")
    public List<BaseAttrInfo> getAttrList(@PathVariable("skuId") Long skuId){
        return skuInfoService.getBaseAttrInfo(skuId);
    }
}
