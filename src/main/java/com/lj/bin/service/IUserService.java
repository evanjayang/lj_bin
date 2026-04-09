package com.lj.bin.service;

import com.lj.bin.domain.User;
import com.lj.bin.domain.dto.UserLoginDTO;

public interface IUserService {

    User login(UserLoginDTO userLoginDTO);
}
