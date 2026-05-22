package com.accountmanagementservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.accountmanagementservice.external.errordecoder.CustomErrorDecoder;

import feign.codec.ErrorDecoder;

@Configuration
public class FeignClientErrorDecoder 
{
    /**
     * Configuration for Feign Client error decoder.
     * @return ErrorDecoder.
     * @author shivam vishwakarma
     */
    @Bean
    public ErrorDecoder errorDecoder()
    {
        return new CustomErrorDecoder();
    }

}
