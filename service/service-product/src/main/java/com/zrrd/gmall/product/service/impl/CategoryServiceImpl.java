package com.zrrd.gmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zrrd.gmall.model.product.BaseCategory1;
import com.zrrd.gmall.model.product.BaseCategory2;
import com.zrrd.gmall.model.product.BaseCategory3;
import com.zrrd.gmall.product.mapper.BaseCategory1Mapper;
import com.zrrd.gmall.product.mapper.BaseCategory2Mapper;
import com.zrrd.gmall.product.mapper.BaseCategory3Mapper;
import com.zrrd.gmall.product.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.ws.Action;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private BaseCategory1Mapper category1Mapper;
    @Autowired
    private BaseCategory2Mapper category2MapperMapper;
    @Autowired
    private BaseCategory3Mapper category3MapperMapper;

    @Override
    public List<BaseCategory1> getCategory1() {
        return category1Mapper.selectList(null);
    }

    @Override
    public List<BaseCategory2> getCategory2(Long categoery1Id) {
        QueryWrapper<BaseCategory2> wrapper = new QueryWrapper<>();
        wrapper.eq("category1_id", categoery1Id);
        return category2MapperMapper.selectList(wrapper);
    }

    @Override
    public List<BaseCategory3> getCategory3(Long categoery2Id) {
        QueryWrapper<BaseCategory3> wrapper = new QueryWrapper<>();
        wrapper.eq("category2_id", categoery2Id);
        return category3MapperMapper.selectList(wrapper);
    }
}
