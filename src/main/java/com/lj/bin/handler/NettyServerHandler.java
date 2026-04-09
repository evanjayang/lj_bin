package com.lj.bin.handler;

import com.lj.bin.domain.Message;
import com.lj.bin.mapper.MessageMapper;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Timer;

@Component
@ChannelHandler.Sharable
public class NettyServerHandler extends SimpleChannelInboundHandler<String> {

    @Autowired
    private MessageMapper messageMapper;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) throws Exception {

        // 报文格式示例："DTU_SIM_001,type=2"
        String[] parts = msg.split(",");

        if (parts.length == 2 && parts[1].startsWith("type=")) {
            Message message=new Message();
            String type = parts[1].split("=")[1].trim();
            message.setMessagetype((Integer.parseInt(type)));
            //TODO 消息一开始都是未读状态 所以设置为1，后期可以用常量类代替1
            message.setStatus(1);
            message.setCreateBy((parts[0] == "DTU_SIM_001") ? "ywj" : "wsb");
            LocalDateTime now = LocalDateTime.now();
            Date date = Date.from(now.atZone(ZoneId.systemDefault()).toInstant());
            message.setCreateTime(date);
            messageMapper.saveRemoteMessage(message);
        } else {
            System.out.println("无效报文: " + msg);
        }
        ctx.writeAndFlush("Server received: " + msg + "\n");
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
        ctx.close();
    }
}