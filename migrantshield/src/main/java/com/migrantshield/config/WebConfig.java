package com.migrantshield.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
	@Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Expose the "uploads" folder so JSP can access images/PDFs
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}
