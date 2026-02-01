package com.ax.ai.axailoveapp.app;

import cn.hutool.core.lang.UUID;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class loveAppTest {

    @Resource
    private loveApp loveApp;

    @Test
    void doChat() {
        String uuid =  UUID.randomUUID().toString();
        String message = "你好,我最近总是和妻子吵架 为什么啊？";
        String result = loveApp.doChat(message, uuid);
        Assertions.assertNotNull(result);


    }
}