package com.flowired.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary(){
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "AQUI_VA_TU_CLOUD_NAME",
                "api_key", "AQUI_VA_TU_API_KEY",
                "api_secret", "AQUI_VA_TU_API_SECRET"
        ));
    }
}
