package com.zrrd.gmall.product.service;

public interface TestService {
    void testLock() throws InterruptedException;

    String readLock() throws InterruptedException;

    String writeLock();
}
