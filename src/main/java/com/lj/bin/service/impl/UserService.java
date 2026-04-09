package com.lj.bin.service.impl;

import com.lj.bin.domain.User;
import com.lj.bin.domain.dto.UserLoginDTO;
import com.lj.bin.mapper.UserMapper;
import com.lj.bin.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService implements IUserService {

    @Autowired
    private UserMapper userMapper;


    @Override
    public User login(UserLoginDTO userLoginDTO) {

       User user= userMapper.getByUsername(userLoginDTO.getUsername());
       System.out.println(user);
       return user;

    }
}
