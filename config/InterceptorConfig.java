package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import com.interceptor.AuthorizationInterceptor;

@Configuration
public class InterceptorConfig extends WebMvcConfigurationSupport {

	@Bean
	public AuthorizationInterceptor getAuthorizationInterceptor() {
		return new AuthorizationInterceptor();
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		// 在这里添加 .excludePathPatterns("/ai/**")
		// 这样访问 AI 接口时就不会报 401 “请先登录”了
		registry.addInterceptor(getAuthorizationInterceptor())
				.addPathPatterns("/**")
				.excludePathPatterns("/upload/**", "//upload/**","/static/**", "/ai/**", "/shangjia/login", "/yonghu/login"); // 统一放在这里放行

	}

	/**
	 * 配置静态资源映射，解决图片 404 问题
	 */
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		// 1. 映射本地上传文件夹 (解决简历和头像显示问题)
		String path = "E:/作业/毕业设计/【FL0012】基于SpringBoot和微信小程序的大学生校园兼职系统/服务端/xiaoyuanjianzhi/src/main/resources/static/upload/";
		registry.addResourceHandler("/upload/**")
				.addResourceLocations("file:" + path);

		// 2. 保持原有的系统资源路径映射
		registry.addResourceHandler("/**")
				.addResourceLocations("classpath:/resources/")
				.addResourceLocations("classpath:/static/")
				.addResourceLocations("classpath:/admin/")
				.addResourceLocations("classpath:/img/")
				.addResourceLocations("classpath:/front/")
				.addResourceLocations("classpath:/public/");

		super.addResourceHandlers(registry);
	}
}