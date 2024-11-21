package com.neusoft.costAssessmentSystem_server.entity;

import lombok.Data;

@Data
public class CostRequest {
    private String projectName;
    private String city;
    private double dnc;
}

