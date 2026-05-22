package com.accountmanagementservice.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig 
{
    /**
     * Model Mapper Configuration class.
     * @return Modelmapper
     * @author shivam vishwakarma
     */
    @Bean
    public ModelMapper modelMapper()
    {
        return new ModelMapper();
    }
}
