package com.lj.bin.NettyStart;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
/**
 * Netty客户端
 * @author Thor
 * * @公众号 Java架构栈
 * */
public class NettyClient {
    public static void main(String[] args) {
        //创建⼀个线程池⽤于事件循环
        EventLoopGroup eventLoopGroup = new NioEventLoopGroup();
        try {
            //创建客户端启动对象
            Bootstrap bootstrap = new Bootstrap();
            //设置相关参数
            bootstrap.group(eventLoopGroup)
                    //使⽤NioSocketChannel作为客户端的通道
                    .channel(NioSocketChannel.class)
                    //创建通道初始化对象并设置
                    .handler(new ChannelInitializer<SocketChannel>
                            () {
                        //添加业务处理器
                        @Override
                        protected void initChannel(SocketChannel ch) throws Exception {
                            ch.pipeline().addLast(new NettyClientHandler());
                        }
                    });
            System.out.println("netty客户端启动");
            //启动客户端并连接服务器
            ChannelFuture channelFuture =
                    bootstrap.connect("127.0.0.1", 9090).sync();
            //阻塞等待完成操作后关闭通道
            channelFuture.channel().closeFuture().sync();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

