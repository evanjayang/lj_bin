package com.lj.bin.mapper;

import com.lj.bin.BinApplication;
import com.lj.bin.domain.Message;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BinApplication.class) // 替换YourApplication为你的主启动类
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MessageMapperTest {

    @Autowired
    private MessageMapper messageMapper;

    @Test
    public void testFindByMid() {

        System.out.println(messageMapper.findByMid(1));
    }

    @Test
    public void insert(){
        Message message=new Message();
        message.setMessagetype(1);
        //TODO 消息一开始都是未读状态 所以设置为1，后期可以用常量类代替1
        message.setStatus(1);
        message.setCreateBy( "ywj" );
        LocalDateTime now = LocalDateTime.now();
        Date date = Date.from(now.atZone(ZoneId.systemDefault()).toInstant());
        message.setCreateTime(date);
        messageMapper.saveRemoteMessage(message);
    }
    @Test
    public void getall(){
        System.out.println(messageMapper.getAllMessage());
    }
}
