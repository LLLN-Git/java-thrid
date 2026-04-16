package com.cxcy.entity;

import java.util.Date;

public class ConclusionCheck {
    private int id;
    private int projectId;
    private String conclusionReportPath;
    private String fundFinalPath;
    private String achievementList;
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

    public String getConclusionReportPath() {
        return conclusionReportPath;
    }

    public void setConclusionReportPath(String conclusionReportPath) {
        this.conclusionReportPath = conclusionReportPath;
    }

    public String getFundFinalPath() {
        return fundFinalPath;
    }

    public void setFundFinalPath(String fundFinalPath) {
        this.fundFinalPath = fundFinalPath;
    }

    public String getAchievementList() {
        return achievementList;
    }

    public void setAchievementList(String achievementList) {
        this.achievementList = achievementList;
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
