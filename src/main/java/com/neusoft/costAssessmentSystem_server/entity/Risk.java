package com.neusoft.costAssessmentSystem_server.entity;

public class Risk {
    private int projectId; //自增
    private int riskId; //自增
    private String riskName; //不能重名
    private String riskDescription; //风险描述

    private int riskNum; //风险取值

    public Risk(int projectId, int riskId, String riskName, String riskDescription, int riskNum) {
        this.projectId = projectId;
        this.riskId = riskId;
        this.riskName = riskName;
        this.riskDescription = riskDescription;
        this.riskNum = riskNum;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public int getRiskId() {
        return riskId;
    }

    public void setRiskId(int riskId) {
        this.riskId = riskId;
    }

    public String getRiskName() {
        return riskName;
    }

    public void setRiskName(String riskName) {
        this.riskName = riskName;
    }

    public String getRiskDescription() {
        return riskDescription;
    }

    public void setRiskDescription(String riskDescription) {
        this.riskDescription = riskDescription;
    }

    public int getRiskNum() {
        return riskNum;
    }

    public void setRiskNum(int riskNum) {
        this.riskNum = riskNum;
    }
}
