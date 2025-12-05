package com.example.blog.config;

import org.apache.ibatis.plugin.Interceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MybatisConfig {
    @Bean
    public Interceptor sqlLogInterceptor() {
        return new SqlLogInterceptor();
    }
}
