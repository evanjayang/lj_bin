package com.lj.bin.mapper;


import com.lj.bin.domain.Message;


import java.util.List;


public interface MessageMapper {

    List<Message> findByMid(Integer mid);

    int saveRemoteMessage(Message message);

    List<Message> getAllMessage();
}
