package com.zrrd.gmall.mq.recevier;

import com.rabbitmq.client.Channel;
import com.zrrd.gmall.mq.config.DeadLetterMqConfig;
import com.zrrd.gmall.mq.config.DelayedMqConfig;
import lombok.SneakyThrows;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@ComponentScan
@Configuration
public class ConfirmReceiver {

    //监听消息测试
    @SneakyThrows
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(value = "queue.confirm", autoDelete = "false"),
            exchange = @Exchange(value = "exchange.confirm", autoDelete = "false"),
            key = {"routing.confirm"}
    ))
    public void process(Message message, Channel channel) throws IOException {
        //打印获取到的消息
        System.out.println("收到了消息===>" + new String(message.getBody()));
        //消息发送确认回执
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }

    //监听死信消息
    @RabbitListener(queues = DeadLetterMqConfig.queue_dead_2)
    public void msg(String msg) {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("收到了延迟消息====>" + msg+"===>"+sdf.format(new Date()));
    }

    //监听延迟消息
    @RabbitListener(queues = DelayedMqConfig.queue_delay_1)
    public void getMsg(String msg){
        System.out.println("收到延迟消息====>"+msg+"===>"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
    }

}
