package com.zrrd.gmall.payment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zrrd.gmall.model.order.OrderInfo;
import com.zrrd.gmall.model.payment.PaymentInfo;

public interface PaymentService extends IService<PaymentInfo> {
    //保存支付信息（交易记录）
    void savePaymentInfo(OrderInfo orderInfo,String paymentType);
}
