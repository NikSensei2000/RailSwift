package com.railswift.config;
import com.railswift.repository.TrainRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.railswift.interceptors.MyCustomInterceptors;
import com.railswift.interceptors.TimeLoggerInterceptors;


@Configuration
public class InterceptorConfig implements WebMvcConfigurer{


	private final MyCustomInterceptors myCustomInterceptors;
	private final TimeLoggerInterceptors timeLoggerInterceptors;
	
	public InterceptorConfig(MyCustomInterceptors myCustomInterceptors,TimeLoggerInterceptors timeLoggerInterceptors) {
		this.myCustomInterceptors=myCustomInterceptors;
		this.timeLoggerInterceptors=timeLoggerInterceptors;
	}
	
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(myCustomInterceptors).addPathPatterns("/api/v1/train/**");
		registry.addInterceptor(timeLoggerInterceptors).addPathPatterns("/api/v1/train/**");
//		registry.addInterceptor(myCustomInterceptors).addPathPatterns("/train/**","/station").excludePathPatterns("/train/getById");
	}

	
}
