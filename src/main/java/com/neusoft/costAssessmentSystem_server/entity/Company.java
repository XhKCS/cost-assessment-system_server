package com.neusoft.costAssessmentSystem_server.entity;

import com.neusoft.costAssessmentSystem_server.util.DateUtil;


public class Company {
    private String companyName; //企业名称，不能重名
    private String managerName; // 企业管理员名称
    private String createTime;

    public Company() {}

    public Company(String companyName, String managerName) {
        this.companyName = companyName;
        this.managerName = managerName;
        this.createTime = DateUtil.getCurrentTimeStr();
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
