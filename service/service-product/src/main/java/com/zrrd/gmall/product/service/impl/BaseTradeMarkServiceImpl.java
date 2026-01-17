package com.zrrd.gmall.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zrrd.gmall.model.product.BaseTrademark;
import com.zrrd.gmall.product.mapper.BaseTradeMarkMapper;
import com.zrrd.gmall.product.service.BaseTradeMarkService;
import org.springframework.stereotype.Service;

@Service
public class BaseTradeMarkServiceImpl extends ServiceImpl<BaseTradeMarkMapper, BaseTrademark> implements BaseTradeMarkService {
}
