package com.smartpdr.common.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "smartpdr.jwt")
public class JwtProperties {

    private String secret;
    private long expirationMillis;
}