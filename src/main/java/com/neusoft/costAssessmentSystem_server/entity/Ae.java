package com.neusoft.costAssessmentSystem_server.entity;

public class Ae {
    private int belongProjectId; //所属的项目的Id，主键，与Project一对一
    private double swf;
    private double rdf;

    public Ae(int belongProjectId, double swf, double rdf){
        this.belongProjectId = belongProjectId;
        this.swf = swf;
        this.rdf = rdf;
    }

    public int getBelongProjectId() {
        return belongProjectId;
    }

    public void setBelongProjectId(int belongProjectId) {
        this.belongProjectId = belongProjectId;
    }

    public double getSwf() {
        return swf;
    }

    public void setSwf(double swf) {
        this.swf = swf;
    }

    public double getRdf() {
        return rdf;
    }

    public void setRdf(double rdf) {
        this.rdf = rdf;
    }
}
