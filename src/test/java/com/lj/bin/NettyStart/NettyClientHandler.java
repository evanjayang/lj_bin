package com.lj.bin.NettyStart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.nio.charset.StandardCharsets;
/**
 * @author Thor
 * @公众号 Java架构栈
 */
public class NettyClientHandler extends
        ChannelInboundHandlerAdapter {
    /**
     * 当客户端完成连接服务器则触发该⽅法
     * @param ctx
     */
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws
            Exception {
        ByteBuf buf = Unpooled.copiedBuffer("hello server".getBytes(StandardCharsets.UTF_8));
        ctx.writeAndFlush(buf);
    }
/**
 * 当通道有读取事件时触发该⽅法
 * @param ctx
 * @param msg
 */
@Override
public void channelRead(ChannelHandlerContext ctx, Object msg)
        throws Exception {
    ByteBuf buf = (ByteBuf) msg;
    System.out.println("来⾃服务器 "+ctx.channel().remoteAddress()+"的消 息："+buf.toString(StandardCharsets.UTF_8));
}

    /**
     * 出现异常时关闭通道
     * @param ctx
     * @param cause
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception { ctx.close();
    }
}
