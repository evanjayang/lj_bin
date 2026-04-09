package com.lj.bin.service;

import com.github.pagehelper.PageInfo;
import com.lj.bin.domain.Message;

import java.util.List;

public interface IMessageService {

    List<Message> findByMid(Integer mid);

    PageInfo<Message> getAllMessage(int page);
}
