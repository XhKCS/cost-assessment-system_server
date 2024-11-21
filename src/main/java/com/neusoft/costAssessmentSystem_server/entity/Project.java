package com.neusoft.costAssessmentSystem_server.entity;

import com.neusoft.costAssessmentSystem_server.util.DateUtil;

public class Project {
    private int projectId; //自增
    private String projectName; //不能重名
    private String belongCompany; //所属的公司
    private String evaluatorName; //负责的评估师姓名
    private String functionDescription; //功能描述
    //项目状态  1：待提交基本信息  2：功能点待评估  3：功能点评估完成，综合造价待评估  4：综合造价评估完成
    private int state; // 1 or 2 or 3 or 4
    private int ufp; // 未调整的功能点数，与子功能列表关联
    private double fpAf; // 功能点数调整因子，内部具体参数在fpAfDetail类中
    private double dfp; // 调整后的功能点数，就是后续综合造价评估所需的参数S
    // 子功能列表和fpAfDetail需通过projectName在相应biz层获取
    // 以下是综合造价评估所需部分
    private double ae; //单位需转化为人月
    // ae的具体参数如SWF,RDF,PDR等，需要另一组另外建一个实体类存放，通过belongProjectId与Project关联
    private double personMonthRate; //基准人月费率，单位为万元/人月
    private double dnc; // 直接非人力成本，单位为万元
    private double rsk; //风险等级因子
    private double qualityFactor; //质量等级因子
    private double esdc; //最终的综合造价
    // esdc = (ae * personMonthRate + dnc) * rsk * qualityFactor
    private String createTime; //创建时间，后端自动生成

    public Project() {}

    public Project(String projectName, String belongCompany, String evaluatorName, String functionDescription) {
        this.projectName = projectName;
        this.belongCompany = belongCompany;
        this.evaluatorName = evaluatorName;
        this.functionDescription = functionDescription;
        this.state = 1; // 刚创建的项目status为1
        this.ufp = 0;
        this.fpAf = 0;
        this.dfp = 0;
        this.ae = 0;
        this.personMonthRate = 0;
        this.dnc = 0;
        this.rsk = 0;
        this.qualityFactor = 0;
        this.esdc = 0;
        this.createTime = DateUtil.getCurrentTimeStr();
    }

    @Override
    public String toString() {
        return "Project{" +
                "projectId=" + projectId +
                ", projectName='" + projectName + '\'' +
                ", belongCompany='" + belongCompany + '\'' +
                ", evaluatorName='" + evaluatorName + '\'' +
                ", functionDescription='" + functionDescription + '\'' +
                ", state=" + state +
                ", ufp=" + ufp +
                ", fpAf=" + fpAf +
                ", dfp=" + dfp +
                ", ae=" + ae +
                ", personMonthRate=" + personMonthRate +
                ", dnc=" + dnc +
                ", rsk=" + rsk +
                ", qualityFactor=" + qualityFactor +
                ", esdc=" + esdc +
                ", createTime='" + createTime + '\'' +
                '}';
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getBelongCompany() {
        return belongCompany;
    }

    public void setBelongCompany(String belongCompany) {
        this.belongCompany = belongCompany;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public void setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
    }

    public String getFunctionDescription() {
        return functionDescription;
    }

    public void setFunctionDescription(String functionDescription) {
        this.functionDescription = functionDescription;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public int getUfp() {
        return ufp;
    }

    public void setUfp(int ufp) {
        this.ufp = ufp;
        dfp = ufp * fpAf;
    }

    public double getFpAf() {
        return fpAf;
    }

    public void setFpAf(double fpAf) {
        this.fpAf = fpAf;
        dfp = ufp * fpAf;
    }

    public double getDfp() {
        dfp = ufp * fpAf;
        return dfp;
    }

    public void setDfp(double dfp) {
        this.dfp = dfp;
    }

    public double getAe() {
        return ae;
    }

    public void setAe(double ae) {
        this.ae = ae;
    }

    public double getPersonMonthRate() {
        return personMonthRate;
    }

    public void setPersonMonthRate(double personMonthRate) {
        this.personMonthRate = personMonthRate;
    }

    public double getDnc() {
        return dnc;
    }

    public void setDnc(double dnc) {
        this.dnc = dnc;
    }

    public double getRsk() {
        return rsk;
    }

    public void setRsk(double rsk) {
        this.rsk = rsk;
    }

    public double getQualityFactor() {
        return qualityFactor;
    }

    public void setQualityFactor(double qualityFactor) {
        this.qualityFactor = qualityFactor;
    }

    public double getEsdc() {
        esdc = (ae * personMonthRate + dnc) * rsk * qualityFactor;
        return esdc;
    }

    public void setEsdc(double esdc) {
        this.esdc = esdc;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
