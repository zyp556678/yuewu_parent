package com.zrrd.gmall.webll.controller;

import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.order.fegin.OrderFeginClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class OrderController {

    @Autowired
    private OrderFeginClient orderFeginClient;

    //确认订单
    @GetMapping("/trade.html")
    public String trade(Model model){
        //使用fegin组件 向订单服务发起请求 获取结算数据
        Result<Map<String, Object>> trade = orderFeginClient.trade();
        System.out.println("结算订单数据====>"+trade.getData());
        model.addAllAttributes(trade.getData());
        return "order/trade";
    }

}
