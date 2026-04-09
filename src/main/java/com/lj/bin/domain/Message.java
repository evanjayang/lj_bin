package com.lj.bin.domain;

import lombok.Data;

@Data
public class Message extends BaseEntity{


    /** 消息的id */
    private Long id;

    /** 消息的类型 */
    private Integer messagetype;

    /** 消息的处理状态 */
    private Integer status;


}
