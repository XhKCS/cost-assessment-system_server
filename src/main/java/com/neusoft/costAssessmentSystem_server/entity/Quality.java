package com.neusoft.costAssessmentSystem_server.entity;

public class Quality {
    private Integer projectId;
    private float completion;
    private float performance;
    private float security;
    private float maintainability;
    private float qualityFactor;
    public Quality() {

    }

    public float getCompletion() {
        return completion;
    }

    public void setCompletion(float completion) {
        this.completion = completion;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public float getPerformance() {
        return performance;
    }

    public void setPerformance(float performance) {
        this.performance = performance;
    }

    public float getSecurity() {
        return security;
    }

    public void setSecurity(float security) {
        this.security = security;
    }

    public float getMaintainability() {
        return maintainability;
    }

    public void setMaintainability(float maintainability) {
        this.maintainability = maintainability;
    }

    public float getQualityFactor() {
        return qualityFactor;
    }

    public void setQualityFactor(float qualityFactor) {
        this.qualityFactor = qualityFactor;
    }
}
