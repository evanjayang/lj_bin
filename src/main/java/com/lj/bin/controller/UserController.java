package com.lj.bin.controller;


import com.lj.bin.domain.Bin;
import com.lj.bin.domain.JwtProperties;
import com.lj.bin.domain.User;
import com.lj.bin.domain.dto.UserLoginDTO;
import com.lj.bin.domain.vo.UserLoginVO;
import com.lj.bin.service.impl.UserService;
import com.lj.bin.util.JsonResult;
import com.lj.bin.util.JwtUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/user")
@Api(tags = "用户管理接口")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtProperties jwtProperties;


    @PostMapping("/login")
    @ApiOperation(value = "登录", notes = "使用账号和密码进行登录")
    public JsonResult<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO){

        User user=userService.login(userLoginDTO);

        Map<String, Object> claims = new HashMap<>();
        claims.put("userid",user.getId());
        String token = JwtUtil
                .createJWT(
                        jwtProperties.getAdminSecretKey(),
                        jwtProperties.getAdminTtl(),
                        claims);

        UserLoginVO userLoginVO=UserLoginVO.builder()
                .id((user.getId()))
                .phonenumber(user.getPhonenumber())
                .token(token)
                .build();
        return new JsonResult<>(200, userLoginVO);
    }

//    @GetMapping("/detail")
//    public JsonResult<Bin> getdetail(@PathVariable int bid){
//        return null;
//    }
}
