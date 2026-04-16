package com.cxcy.dao;

import com.cxcy.entity.MidtermCheck;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MidtermDAO {
    public void addMidtermCheck(MidtermCheck midtermCheck) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO midterm_check (project_id, midterm_report_path, fund_usage, stage_achievement_desc, submit_time, audit_status) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, midtermCheck.getProjectId());
            ps.setString(2, midtermCheck.getMidtermReportPath());
            ps.setString(3, midtermCheck.getFundUsage());
            ps.setString(4, midtermCheck.getStageAchievementDesc());
            ps.setDate(5, new java.sql.Date(midtermCheck.getSubmitTime().getTime()));
            ps.setString(6, midtermCheck.getAuditStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public MidtermCheck getMidtermCheckByProjectId(int projectId) {
        MidtermCheck midtermCheck = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM midterm_check WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            if (rs.next()) {
                midtermCheck = new MidtermCheck();
                midtermCheck.setId(rs.getInt("id"));
                midtermCheck.setProjectId(rs.getInt("project_id"));
                midtermCheck.setMidtermReportPath(rs.getString("midterm_report_path"));
                midtermCheck.setFundUsage(rs.getString("fund_usage"));
                midtermCheck.setStageAchievementDesc(rs.getString("stage_achievement_desc"));
                midtermCheck.setSubmitTime(rs.getDate("submit_time"));
                midtermCheck.setAuditStatus(rs.getString("audit_status"));
                midtermCheck.setAuditOpinion(rs.getString("audit_opinion"));
                midtermCheck.setAuditTime(rs.getDate("audit_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return midtermCheck;
    }

    public void updateMidtermCheckStatus(int projectId, String status, String auditOpinion) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE midterm_check SET audit_status = ?, audit_opinion = ?, audit_time = ? WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, auditOpinion);
            ps.setDate(3, new java.sql.Date(new Date().getTime()));
            ps.setInt(4, projectId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
