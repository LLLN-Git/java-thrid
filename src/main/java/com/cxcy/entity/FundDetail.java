package com.cxcy.entity;

import java.util.Date;

public class FundDetail {
    private int id;
    private int projectId;
    private Date useDate;
    private String fundPurpose;
    private double useAmount;
    private String voucherPath;
    private int registerUser;
    private Date registerTime;
    private String auditStatus;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public Date getUseDate() {
        return useDate;
    }

    public void setUseDate(Date useDate) {
        this.useDate = useDate;
    }

    public String getFundPurpose() {
        return fundPurpose;
    }

    public void setFundPurpose(String fundPurpose) {
        this.fundPurpose = fundPurpose;
    }

    public double getUseAmount() {
        return useAmount;
    }

    public void setUseAmount(double useAmount) {
        this.useAmount = useAmount;
    }

    public String getVoucherPath() {
        return voucherPath;
    }

    public void setVoucherPath(String voucherPath) {
        this.voucherPath = voucherPath;
    }

    public int getRegisterUser() {
        return registerUser;
    }

    public void setRegisterUser(int registerUser) {
        this.registerUser = registerUser;
    }

    public Date getRegisterTime() {
        return registerTime;
    }

    public void setRegisterTime(Date registerTime) {
        this.registerTime = registerTime;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }
}
