package com.neusoft.costAssessmentSystem_server.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EvaluationResult {
    private Long id;
    private Long projectId;
    private String city;
    private BigDecimal dnc;
    private BigDecimal personMonthRate;
    private BigDecimal esdc;
    private LocalDateTime createTime;
}
