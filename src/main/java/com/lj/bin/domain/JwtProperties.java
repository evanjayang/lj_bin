package com.lj.bin.domain;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix ="ljbin.jwt")
public class JwtProperties {

    /**
     * jwt
     */
    private String adminSecretKey;
    private long adminTtl;
    private String adminTokenName;
}
