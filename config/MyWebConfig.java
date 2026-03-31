package com.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

/**
 * 资源映射配置
 */


    @Configuration
    public class MyWebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 尝试在 file: 后面加三个斜杠，并确保路径最后有双斜杠
        String path = "E:\\作业\\毕业设计\\基于SpringBoot和微信小程序的大学生校园兼职系统\\服务端\\xiaoyuanjianzhi\\src\\main\\resources\\static\\upload\\";
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:///" + path);
    }
    }
