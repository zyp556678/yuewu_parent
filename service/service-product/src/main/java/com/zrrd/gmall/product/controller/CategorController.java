package com.zrrd.gmall.product.controller;

import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.model.product.BaseCategory1;
import com.zrrd.gmall.model.product.BaseCategory2;
import com.zrrd.gmall.model.product.BaseCategory3;
import com.zrrd.gmall.product.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Api(tags = "商品三级分类API接口")
@RestController
@RequestMapping("/admin/product")
public class CategorController {

    @Autowired
    private CategoryService categoryService;

    //获取一级分类
    @ApiOperation("获取一级分类")
    @GetMapping("/getCategory1")
    public Result<List<BaseCategory1>> getCategory1(){
        List<BaseCategory1> category1List = categoryService.getCategory1();
        return Result.ok(category1List);
    }

    //根据一级分类ID获取二级分类
    @ApiOperation("获取二级分类")
    @GetMapping("/getCategory2/{category1Id}")
    public Result<List<BaseCategory2>> getCategory2(@PathVariable("category1Id") Long category1Id){
        List<BaseCategory2> category2List = categoryService.getCategory2(category1Id);
        return Result.ok(category2List);
    }

    //根据二级分类ID获取三级分类
    @ApiOperation("获取三级分类")
    @GetMapping("/getCategory3/{category2Id}")
    public Result<List<BaseCategory3>> getCategory3(@PathVariable("category2Id") Long category2Id){
        List<BaseCategory3> category3List = categoryService.getCategory3(category2Id);
        return Result.ok(category3List);
    }
}
