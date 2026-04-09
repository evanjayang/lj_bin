package com.lj.bin.service;

import com.lj.bin.BinApplication;
import com.lj.bin.service.impl.MessageService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BinApplication.class) // 替换YourApplication为你的主启动类
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MessageServiceTest {
    @Autowired
    private MessageService messageService;
    @Test
    public void testFindByMid() {

        System.out.println(messageService.findByMid(1));
    }
}
