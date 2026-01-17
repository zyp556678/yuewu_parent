package com.zrrd.gmall.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zrrd.gmall.common.util.HttpClientUtil;
import com.zrrd.gmall.model.enums.OrderStatus;
import com.zrrd.gmall.model.enums.ProcessStatus;
import com.zrrd.gmall.model.order.OrderDetail;
import com.zrrd.gmall.model.order.OrderInfo;
import com.zrrd.gmall.order.mapper.OrderDetailMapper;
import com.zrrd.gmall.order.mapper.OrderInfoMapper;
import com.zrrd.gmall.order.service.OrderService;
import com.zrrd.gmall.rabbit.constant.MqConstant;
import com.zrrd.gmall.rabbit.service.RabbitService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo> implements OrderService {

    @Autowired
    private OrderDetailMapper orderDetailMapper;
    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private RabbitService rabbitService;


    //保存订单
    @Override
    @Transactional
    public Long saveOrderInfo(OrderInfo orderInfo) {
        //计算总金额
        orderInfo.sumTotalAmount();
        //设置订单状态
        orderInfo.setOrderStatus(OrderStatus.UNPAID.name());
        //设置订单交易编号
        String outTradeNo = "zrrd" + System.currentTimeMillis() + "" + new Random().nextInt(1000);
        orderInfo.setOutTradeNo(outTradeNo);
        //设置创建时间
        orderInfo.setCreateTime(new Date());
        //设置订单过期时间为1天后
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        orderInfo.setExpireTime(calendar.getTime());
        //设置订单进度
        orderInfo.setProcessStatus(ProcessStatus.UNPAID.name());
        //设置订单描述--> 设置为 订单明细中每个商品的名称拼接字符串
        List<OrderDetail> orderDetailList = orderInfo.getOrderDetailList();
        StringBuilder tradeBody = new StringBuilder();
        for (OrderDetail detail : orderDetailList) {
            tradeBody.append(detail.getSkuName() + " ");
        }
        //如果订单描述长度超过100 只保留前100位文字
        if (tradeBody.toString().length() > 100) {
            orderInfo.setTradeBody(tradeBody.toString().substring(0, 100));
        } else {
            orderInfo.setTradeBody(tradeBody.toString());
        }
        //保存订单信息
        this.save(orderInfo);

        //遍历订单明细集合
        for (OrderDetail detail : orderDetailList) {
            //设置订单ID
            detail.setOrderId(orderInfo.getId());
            //保存订单明细
            orderDetailMapper.insert(detail);
        }

        //发送延迟消息(10S)
        rabbitService.sendDelayMessage(MqConstant.EXCHANGE_DIRECT_ORDER_CANCEL,
                MqConstant.ROUTING_ORDER_CANCEL,
                orderInfo.getId(),
                MqConstant.DELAY_TIME);
        System.out.println("发送延迟消息===>"+orderInfo.getId());


        //返回新增的订单ID
        return orderInfo.getId();
    }

    @Override
    public String getTradeNo(String userId) {
        //生成一个流水号
        String tradeNo = UUID.randomUUID().toString().replace("-", "");
        //存入Redis
        redisTemplate.opsForValue().set(this.getNoKey(userId), tradeNo);
        //返回流水号
        return tradeNo;
    }

    @Override
    public boolean checkTradeNo(String userId, String tradeNo) {
        //从Redis中获取流水号
        String tradeCacheNo = (String) redisTemplate.opsForValue().get(this.getNoKey(userId));
        //返回比较结果
        return tradeNo.equals(tradeCacheNo);
    }

    @Override
    public void deleteTradeNo(String userId) {
        //从Redis中删除流水号
        redisTemplate.delete(this.getNoKey(userId));
    }

    @Override
    public boolean checkStock(Long skuId, Integer skuNum) {
        System.out.println("检查库存===>");
        System.out.println(skuId);
        System.out.println(skuNum);
        //远程请求调用库存服务
        String result = HttpClientUtil.doGet("http://localhost:9001/hasStock?skuId=" + skuId + "&num=" + skuNum);
        System.out.println("检查结果====>"+result);
        return "1".equals(result);
    }

    @Override
    public void updateOrderStatus(Long orderID, ProcessStatus processStatus) {
        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setId(orderID);
        orderInfo.setProcessStatus(processStatus.name());
        orderInfo.setOrderStatus(processStatus.getOrderStatus().name());
        //执行更新
        this.updateById(orderInfo);

    }

    @Override
    public OrderInfo getOrderInfo(Long orderId) {
        //获取订单基本信息
        OrderInfo orderInfo = this.getById(orderId);
        //获取订单明细信息
        QueryWrapper<OrderDetail> wrapper = new QueryWrapper<>();
        wrapper.eq("order_id",orderId);
        List<OrderDetail> detailList = orderDetailMapper.selectList(wrapper);
        //设置明细集合
        orderInfo.setOrderDetailList(detailList);
        return orderInfo;
    }

    //定义redis存流水号的key
    private String getNoKey(String userId) {
        return "user:" + userId + ":tradeNo";
    }
}
