package com.istad.pisey.e_commerce.config;

import com.istad.pisey.e_commerce.utils.ResourcePrefix;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// WebMvcConfigurer = Default configuration
@Configuration
public class ResourceHandlersConfig implements WebMvcConfigurer {

    @Value("${media.location}")
    private String mediaLocation;

    @Value("${media.client-path}")
    private String mediaClientPath;
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Set client part
        // it will find location of media.location = D:\\spring-13\\Image\\
        registry.addResourceHandler(mediaClientPath + "/**")
                .addResourceLocations(ResourcePrefix.FILE + mediaLocation);

    }
}
