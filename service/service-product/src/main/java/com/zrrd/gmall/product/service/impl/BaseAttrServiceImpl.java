package com.zrrd.gmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zrrd.gmall.model.product.BaseAttrInfo;
import com.zrrd.gmall.model.product.BaseAttrValue;
import com.zrrd.gmall.product.mapper.BaseAttrInfoMapper;
import com.zrrd.gmall.product.mapper.BaseAttrValueMapper;
import com.zrrd.gmall.product.service.BaseAttrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BaseAttrServiceImpl  implements BaseAttrService {

    @Autowired
    private BaseAttrInfoMapper baseAttrInfoMapper;
    @Autowired
    private BaseAttrValueMapper baseAttrValueMapper;


    @Override
    public List<BaseAttrInfo> getAttrInfoList(Long category1Id, Long category2Id, Long category3Id) {
        return baseAttrInfoMapper.getAttrInfoList(category1Id,category2Id,category3Id);
    }

    //修改或者添加属性
    @Override
    @Transactional
    public void saveAttrInfo(BaseAttrInfo baseAttrInfo) {
        //如果ID为空->添加
        if(baseAttrInfo.getId() == null){
            //将传递过来的数据 添加到平台属性表
            baseAttrInfoMapper.insert(baseAttrInfo);
        }else{
            //修改操作
            baseAttrInfoMapper.updateById(baseAttrInfo);
        }
        //删除原本关联的是属性值
        QueryWrapper<BaseAttrValue> wrapper = new QueryWrapper<>();
        wrapper.eq("attr_id",baseAttrInfo.getId() );
        baseAttrValueMapper.delete(wrapper);

        //获取传递过来的属性值
        List<BaseAttrValue> attrValueList = baseAttrInfo.getAttrValueList();
        //遍历
        for (BaseAttrValue baseAttrValue : attrValueList) {
            //设置关联的属性id
            baseAttrValue.setAttrId(baseAttrInfo.getId());
            baseAttrValueMapper.insert(baseAttrValue);
        }

    }

    //根据属性ID获取属性值的集合
    @Override
    public List<BaseAttrValue> getAttrInfo(Long attrId) {
        //根据属性ID 查询属性值表
        QueryWrapper<BaseAttrValue> wrapper = new QueryWrapper<>();
        wrapper.eq("attr_id",attrId);
        List<BaseAttrValue> baseAttrValues = baseAttrValueMapper.selectList(wrapper);
        return baseAttrValues;
    }
}
