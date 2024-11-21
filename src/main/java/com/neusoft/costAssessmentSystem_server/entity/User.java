package com.neusoft.costAssessmentSystem_server.entity;

import com.neusoft.costAssessmentSystem_server.util.DateUtil;

public class User {
    private String userName; //使用用户名加密码登录，不能重名
    private String phoneNumber;
    private String email;  // 邮箱可以不填
    private String password;
    private int userType; // 1：企业管理员（可以创建项目并分配给本企业的评估师进行评估）  2：评估师
    private String belongCompany; //所属企业
    private String createTime; //创建时间，后端自动生成
    private String imgUrl; //头像图片Url

    public User() {}

    public User(String userName, String phoneNumber, String email, String password, int userType, String belongCompany, String imgUrl) {
        this.userName = userName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.password = password;
        this.userType = userType;
        this.belongCompany = belongCompany;
        this.imgUrl = imgUrl;
        this.createTime = DateUtil.getCurrentTimeStr();
    }

//    public User(String userName, String phoneNumber, String password, int userType, String belongCompany, String imgUrl) {
//        this.userName = userName;
//        this.phoneNumber = phoneNumber;
//        this.email = "";
//        this.password = password;
//        this.userType = userType;
//        this.belongCompany = belongCompany;
//        this.imgUrl = imgUrl;
//        this.createTime = DateUtil.getCurrentTimeStr();
//    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getUserType() {
        return userType;
    }

    public void setUserType(int userType) {
        this.userType = userType;
    }

    public String getBelongCompany() {
        return belongCompany;
    }

    public void setBelongCompany(String belongCompany) {
        this.belongCompany = belongCompany;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }
}
