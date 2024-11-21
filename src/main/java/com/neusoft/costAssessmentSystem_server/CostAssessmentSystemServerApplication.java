package com.neusoft.costAssessmentSystem_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.oas.annotations.EnableOpenApi;

@EnableOpenApi
@SpringBootApplication
public class CostAssessmentSystemServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CostAssessmentSystemServerApplication.class, args);
    }

}
