package com.ax.ai.axailoveapp.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "spring.ai.memory.redis")
@Data
public class RedisMemoryConfig {

    private String host;
    private Integer port;
    private Integer timeout;

}
