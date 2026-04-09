package com.lj.bin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lj.bin.domain.Message;
import com.lj.bin.mapper.MessageMapper;
import com.lj.bin.service.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService implements IMessageService {
    @Autowired
    private MessageMapper messageMapper;

    @Override
    public List<Message> findByMid(Integer mid) {
        return messageMapper.findByMid(mid);
    }

    @Override
    public PageInfo<Message> getAllMessage(int page) {
        PageHelper.startPage(page, 10);
        List<Message> messages = messageMapper.getAllMessage();
        return new PageInfo<>(messages);
    }
}
