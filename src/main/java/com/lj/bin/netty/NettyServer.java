package com.lj.bin.netty;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.net.InetSocketAddress;

@Component
public class NettyServer implements CommandLineRunner {

    @Autowired
    @Qualifier("nettyServerBootstrap")
    private ServerBootstrap serverBootstrap;

    @Autowired
    private InetSocketAddress tcpPort;

    @Override
    public void run(String... args) throws Exception {
        ChannelFuture future = serverBootstrap.bind(tcpPort).sync();
        System.out.println("Netty server started on port: " + tcpPort.getPort());
        future.channel().closeFuture().sync();
        System.out.println("Ne313");
    }
}