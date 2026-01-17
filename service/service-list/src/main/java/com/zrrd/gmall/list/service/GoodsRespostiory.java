package com.zrrd.gmall.list.service;

import com.zrrd.gmall.model.list.Goods;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Service;

//操作Es的接口
@Service
public interface GoodsRespostiory extends ElasticsearchRepository<Goods,Long> {
}
