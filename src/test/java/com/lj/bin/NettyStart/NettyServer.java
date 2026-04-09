package com.lj.bin.NettyStart;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;

public class NettyServer {
    public static void main(String[] args){
        //创建只处理连接请求的线程组
        EventLoopGroup bossGroup = new NioEventLoopGroup(1);
        //创建处理客户端读写业务的线程组
        EventLoopGroup workGroup = new NioEventLoopGroup(10);
        try {
            //创建服务端启动对象
            ServerBootstrap bootstrap = new ServerBootstrap();
            //配置参数
            bootstrap.group(bossGroup,workGroup)
            //使⽤NioServerSocketChannel作为服务器的通道
                    .channel(NioServerSocketChannel.class)
                    //当服务器请求处理线程全满时，⽤于临时存放已完成三次握
                    .option(ChannelOption.SO_BACKLOG,1024)
                    //创建通道初始化对象并设置
                    .childHandler(new ChannelInitializer<SocketChannel>() {
                                              @Override
                                              protected void initChannel(SocketChannel ch) throws Exception {
                                                  //执⾏具体的业务，添加workerGroup的SocketChannel处理器

                                                  ch.pipeline().addLast(new NettyServerHandler());
                                              }
                                          });
            System.out.println("netty服务端启动");
            //同步绑定9090端⼝，并启动服务器
            ChannelFuture channelFuture = bootstrap.bind(9090).sync();
            //只要服务没关闭，该⽅法⼀直同步阻塞
            channelFuture.channel().closeFuture().sync();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }finally {
            //断开所有连接并清理内存
            bossGroup.shutdownGracefully();
            workGroup.shutdownGracefully();
        }
    }
}


