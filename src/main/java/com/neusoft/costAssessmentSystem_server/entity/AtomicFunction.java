package com.neusoft.costAssessmentSystem_server.entity;

import com.neusoft.costAssessmentSystem_server.util.CalculateUtil;

// 最小子功能
public class AtomicFunction {
    private int functionId; //自增
    private String functionName; //同一项目内的功能不能重名
    private int belongProjectId; //所属的项目的Id
    private String functionType; // ILF/EIF/EI/EO/EQ
    private String complexity; // 低/中/高
    private int fp;

    public AtomicFunction() {}

    public AtomicFunction(String functionName, int belongProjectId, String functionType, String complexity) {
        this.functionName = functionName;
        this.belongProjectId = belongProjectId;
        this.functionType = functionType;
        this.complexity = complexity;
        this.fp = CalculateUtil.calculateFp(functionType, complexity);
    }

    public int getFunctionId() {
        return functionId;
    }

    public void setFunctionId(int functionId) {
        this.functionId = functionId;
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public int getBelongProjectId() {
        return belongProjectId;
    }

    public void setBelongProjectId(int belongProjectId) {
        this.belongProjectId = belongProjectId;
    }

    public String getFunctionType() {
        return functionType;
    }

    public void setFunctionType(String functionType) {
        this.functionType = functionType;
//        fp = FpCalculateUtil.calculateFp(functionType, complexity);
    }

    public String getComplexity() {
        return complexity;
    }

    public void setComplexity(String complexity) {
        this.complexity = complexity;
//        fp = FpCalculateUtil.calculateFp(functionType, complexity);
    }

    public int getFp() {
        fp = CalculateUtil.calculateFp(functionType, complexity);
        return fp;
    }

    public void setFp(int fp) {
        this.fp = fp;
    }
}
