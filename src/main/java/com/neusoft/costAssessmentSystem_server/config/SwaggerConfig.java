package com.neusoft.costAssessmentSystem_server.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
public class SwaggerConfig {
    @Bean
    public Docket createRestApi() {
        return new Docket(DocumentationType.OAS_30) // 与 v2 不同
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.neusoft.costAssessmentSystem_server.controller")) // 设置扫描包路径
                .build();
    }
}
