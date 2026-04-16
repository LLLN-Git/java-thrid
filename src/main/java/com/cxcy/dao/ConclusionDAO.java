package com.cxcy.dao;

import com.cxcy.entity.ConclusionCheck;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class ConclusionDAO {
    public void addConclusionCheck(ConclusionCheck conclusionCheck) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO conclusion_check (project_id, conclusion_report_path, fund_final_path, achievement_list, submit_time, audit_status) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, conclusionCheck.getProjectId());
            ps.setString(2, conclusionCheck.getConclusionReportPath());
            ps.setString(3, conclusionCheck.getFundFinalPath());
            ps.setString(4, conclusionCheck.getAchievementList());
            ps.setDate(5, new java.sql.Date(conclusionCheck.getSubmitTime().getTime()));
            ps.setString(6, conclusionCheck.getAuditStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public ConclusionCheck getConclusionCheckByProjectId(int projectId) {
        ConclusionCheck conclusionCheck = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM conclusion_check WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            if (rs.next()) {
                conclusionCheck = new ConclusionCheck();
                conclusionCheck.setId(rs.getInt("id"));
                conclusionCheck.setProjectId(rs.getInt("project_id"));
                conclusionCheck.setConclusionReportPath(rs.getString("conclusion_report_path"));
                conclusionCheck.setFundFinalPath(rs.getString("fund_final_path"));
                conclusionCheck.setAchievementList(rs.getString("achievement_list"));
                conclusionCheck.setSubmitTime(rs.getDate("submit_time"));
                conclusionCheck.setAuditStatus(rs.getString("audit_status"));
                conclusionCheck.setAuditOpinion(rs.getString("audit_opinion"));
                conclusionCheck.setAuditTime(rs.getDate("audit_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return conclusionCheck;
    }

    public void updateConclusionCheckStatus(int projectId, String status, String auditOpinion) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE conclusion_check SET audit_status = ?, audit_opinion = ?, audit_time = ? WHERE project_id = ?";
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
