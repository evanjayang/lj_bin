package com.lj.bin.domain;

import lombok.Data;

import java.util.List;

@Data
public class Bin extends BaseEntity{

    /** 垃圾桶的id */
    private Long id;

    /** 垃圾桶的类型 */
    private Integer type;

    /** 垃圾桶的状态 */
    private Integer status;

    /** 垃圾桶的消息*/
    private List<Message> messages;


}
