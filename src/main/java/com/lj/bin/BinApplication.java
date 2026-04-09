package com.lj.bin;

import com.lj.bin.domain.JwtProperties;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.swagger2.annotations.EnableSwagger2;


@SpringBootApplication
@MapperScan("com.lj.bin.mapper")
@EnableSwagger2
@Slf4j
public class BinApplication {

    public static void main(String[] args){
        SpringApplication.run(BinApplication.class,args);
        log.info("垃圾桶项目启动");


    }
}
