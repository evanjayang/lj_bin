package com.lj.bin.controller;

import com.github.pagehelper.PageInfo;
import com.lj.bin.domain.JwtProperties;
import com.lj.bin.domain.Message;
import com.lj.bin.service.impl.MessageService;
import com.lj.bin.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @Autowired
    private JwtProperties jwtProperties;


    @GetMapping("/{mid}")
    public JsonResult<List<Message>> findByMid(@PathVariable Long mid){
        List<Message> data=messageService.findByMid(mid.intValue());
        return new JsonResult<>(200,data);
    }

    @GetMapping
    public JsonResult<List<Message>> findByMid1(@RequestParam Long mid) {
        List<Message> data = messageService.findByMid(mid.intValue());
        return new JsonResult<>(200, data);
    }

    @GetMapping("/all/{page}")
    public JsonResult<PageInfo<Message>> getAllMessage(@PathVariable int page){
        PageInfo<Message> data= messageService.getAllMessage(page);
        return new JsonResult<>(200,data);
    }

}
