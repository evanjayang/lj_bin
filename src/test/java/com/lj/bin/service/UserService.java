package com.lj.bin.service;

import com.lj.bin.BinApplication;
import com.lj.bin.mapper.UserMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BinApplication.class) // 替换YourApplication为你的主启动类
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserService {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void login(){
        System.out.println(userMapper.getByUsername("ywj"));
    }
}
