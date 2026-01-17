package com.zrrd.gmall.product.controller;

import com.zrrd.gmall.common.result.Result;
import com.zrrd.gmall.product.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/product/test")
public class TestController {

    @Autowired
    private TestService testService;

    //收到请求 处理业务->每次请求都会给redis中num的值+1
    @GetMapping("/testLock")
    public Result testLock() throws InterruptedException {
        testService.testLock();
        return Result.ok();
    }

    //测试读的操作
    @GetMapping("/read")
    public Result<String> read() throws InterruptedException {
        String msg = testService.readLock();
        return Result.ok(msg);
    }

    //测试写的操作
    @GetMapping("/write")
    public Result<String> write(){
        String msg = testService.writeLock();
        return Result.ok(msg);
    }

}
