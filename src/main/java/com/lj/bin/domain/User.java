package com.lj.bin.domain;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity{

    /** 用户的id */
    private Long id;

    /** 消息的id */
    private  String username;

    /** 消息的id */
    private String password;

    /** 消息的id */
    private String phonenumber;

}
