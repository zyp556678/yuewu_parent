package com.zrrd.gmall.payment.service;

import com.alipay.api.AlipayApiException;

public interface AlipayService {

    //发起支付
    String createAliPay(Long orderId) throws AlipayApiException;
}
