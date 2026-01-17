package com.zrrd.gmall.mq.controller;

import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.mq.config.DeadLetterMqConfig;
import com.zrrd.gmall.mq.config.DelayedMqConfig;
import com.zrrd.gmall.rabbit.service.RabbitService;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("/mq")
public class MqController {

    @Autowired
    private RabbitService rabbitService;

    @Autowired
    private RabbitTemplate rabbitTemplate;


    //消息发送测试
    @GetMapping("/sendConfirm")
    public Result sendConfirm() {
        rabbitService.senMessage("exchange.confirm",
                "routing.confirm", "这是一个测试消息");
        return Result.ok();
    }

    //死信实现延迟消息测试
    @GetMapping("/sendDeadLettle")
    public Result sendDeadLettle() {
        rabbitTemplate.convertAndSend(DeadLetterMqConfig.exchange_dead, DeadLetterMqConfig.routing_dead_1, "油桃");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("发送延迟消息====>" + sdf.format(new Date()));
        return Result.ok();
    }

    //延迟插件延迟消息测试
    @GetMapping("/sendDelay")
    public Result sendDelay() {
        //打印当前系统时间
        System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        //发送延迟消息
        rabbitTemplate.convertAndSend(DelayedMqConfig.exchange_delay, DelayedMqConfig.routing_delay, "这是一个油桃", new MessagePostProcessor() {
            //设置延迟发送消息
            @Override
            public Message postProcessMessage(Message message) throws AmqpException {
                //设置延迟时间
                message.getMessageProperties().setDelay(10000);
                //打印发送消息的时间
                System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                return message;
            }
        });
        return Result.ok();
    }
}
