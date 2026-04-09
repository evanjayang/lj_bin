package com.lj.bin.mapper;

import com.lj.bin.domain.User;
import com.lj.bin.domain.dto.UserLoginDTO;

public interface UserMapper {

    User getByUsername(String username);
}
