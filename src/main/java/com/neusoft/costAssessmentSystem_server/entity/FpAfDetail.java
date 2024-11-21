package com.neusoft.costAssessmentSystem_server.entity;

import com.neusoft.costAssessmentSystem_server.util.CalculateUtil;

public class FpAfDetail {
    private int belongProjectId; //所属的项目的Id，主键，与Project一对一
    private int methodType;  // 1：通用系统调整因子法（GSC）  2：规模变更调整因子SF
    private String gscValues; // 长度为14个字符的字符串，分别代表GSC的14个DI取值
    private double vaf; //通用系统调整因子
    private double sf; //规模变更调整因子

    public FpAfDetail() {}

    public FpAfDetail(int belongProjectId, int methodType, String gscValues, double sf) {
        this.belongProjectId = belongProjectId;
        this.methodType = methodType;
        this.gscValues = gscValues;
        this.vaf = CalculateUtil.calculateVaf(gscValues);
        this.sf = sf;
    }

    public int getBelongProjectId() {
        return belongProjectId;
    }

    public void setBelongProjectId(int belongProjectId) {
        this.belongProjectId = belongProjectId;
    }

    public int getMethodType() {
        return methodType;
    }

    public void setMethodType(int methodType) {
        this.methodType = methodType;
    }

    public String getGscValues() {
        return gscValues;
    }

    public void setGscValues(String gscValues) {
        this.gscValues = gscValues;
    }

    public double getVaf() {
        this.vaf = CalculateUtil.calculateVaf(gscValues);
        return vaf;
    }

    public void setVaf(double vaf) {
        this.vaf = vaf;
    }

    public double getSf() {
        return sf;
    }

    public void setSf(double sf) {
        this.sf = sf;
    }
}
