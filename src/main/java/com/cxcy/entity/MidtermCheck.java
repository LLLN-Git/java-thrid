package com.cxcy.entity;

import java.util.Date;

public class MidtermCheck {
    private int id;
    private int projectId;
    private String midtermReportPath;
    private String fundUsage;
    private String stageAchievementDesc;
    private Date submitTime;
    private String auditStatus;
    private String auditOpinion;
    private Date auditTime;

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

    public String getMidtermReportPath() {
        return midtermReportPath;
    }

    public void setMidtermReportPath(String midtermReportPath) {
        this.midtermReportPath = midtermReportPath;
    }

    public String getFundUsage() {
        return fundUsage;
    }

    public void setFundUsage(String fundUsage) {
        this.fundUsage = fundUsage;
    }

    public String getStageAchievementDesc() {
        return stageAchievementDesc;
    }

    public void setStageAchievementDesc(String stageAchievementDesc) {
        this.stageAchievementDesc = stageAchievementDesc;
    }

    public Date getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(Date submitTime) {
        this.submitTime = submitTime;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getAuditOpinion() {
        return auditOpinion;
    }

    public void setAuditOpinion(String auditOpinion) {
        this.auditOpinion = auditOpinion;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }
}
