package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.CostBiz;
import com.neusoft.costAssessmentSystem_server.entity.CostRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/cost")
public class CostController {

    @Autowired
    private CostBiz costBiz;

    @PostMapping("/evaluate")
    public ResponseEntity<Map<String, Object>> evaluateCost(@RequestBody CostRequest request) {
        Map<String, Object> response = new HashMap<>();
        try {
            double esdc = costBiz.calculateESDC(request);
            response.put("esdc", esdc);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}

