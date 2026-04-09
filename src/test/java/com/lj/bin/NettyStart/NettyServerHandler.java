package com.lj.bin.NettyStart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.nio.charset.StandardCharsets;
/**
 * ⾃定义Handler
 * @author Thor
 * @公众号 Java架构栈
 */
public class NettyServerHandler extends
        ChannelInboundHandlerAdapter {

    /**
     * 读取客户端发送来的数据
     * @param ctx 含有Channel和pipeline的上下⽂对象
     * @param msg 客户端发送来的数据
     * @throws Exception
     */
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg)
            throws Exception {
        //将msg转换成ByteBuf,ByteBuf优化了NIO中ByteBuffer的繁琐操作
        ByteBuf buf = (ByteBuf) msg;
        System.out.println("客户端发送的数 据："+buf.toString(StandardCharsets.UTF_8));
    }
    /**
     * 读完完毕后调⽤的⽅法
     * @param ctx
     */
    @Override
    public void channelReadComplete(ChannelHandlerContext ctx)
            throws Exception {
        //创建携带数据的ByteBuf对象
        ByteBuf buf = Unpooled.copiedBuffer("hello client".getBytes(StandardCharsets.UTF_8));
                //向客户端写数据
                ctx.writeAndFlush(buf);
    }

    /**
     * 出现异常时关闭通道
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception { ctx.close();
    }
}