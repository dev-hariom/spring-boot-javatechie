package com.devhari.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {

    @Bean
    @ConditionalOnProperty(name = "prod.process.enabled", havingValue = "true")
    @Primary
    public ProdProcessMessage prodProcessMethod(){
       return new ProdProcessMessage();
    }

    @Bean
    @ConditionalOnMissingBean(ProdProcessMessage.class)
    public DevProcessMessage devProcessMethod(){
        return new DevProcessMessage();
    }
}
