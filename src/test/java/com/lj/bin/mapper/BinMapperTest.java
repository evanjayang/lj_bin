package com.lj.bin.mapper;


import com.lj.bin.BinApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BinApplication.class) // 替换YourApplication为你的主启动类
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BinMapperTest {

    @Autowired
    private BinMapper binMapper;

    @Test
    public void getallbyBid(){
        System.out.println(binMapper.getAllByBid(1));
    }


}
