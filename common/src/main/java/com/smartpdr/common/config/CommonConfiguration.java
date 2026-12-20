package com.smartpdr.common.config;

import com.smartpdr.common.security.JwtProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        CommonProperties.class,
        JwtProperties.class
})
public class CommonConfiguration {
}