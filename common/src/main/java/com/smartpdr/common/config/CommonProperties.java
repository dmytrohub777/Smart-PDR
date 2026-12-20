package com.smartpdr.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "smartpdr")
public class CommonProperties {

    private String applicationName = "Smart PDR";
}