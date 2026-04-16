package com.cxcy.dao;

import com.cxcy.entity.TutorApply;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TutorDAO {
    public void addTutorApply(TutorApply tutorApply) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO tutor_apply (student_id, project_id, tutor_id, apply_reason, apply_time, audit_status) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, tutorApply.getStudentId());
            ps.setInt(2, tutorApply.getProjectId());
            ps.setInt(3, tutorApply.getTutorId());
            ps.setString(4, tutorApply.getApplyReason());
            ps.setDate(5, new java.sql.Date(tutorApply.getApplyTime().getTime()));
            ps.setString(6, tutorApply.getAuditStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public List<TutorApply> getTutorAppliesByTutorId(int tutorId) {
        List<TutorApply> tutorApplies = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM tutor_apply WHERE tutor_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, tutorId);
            rs = ps.executeQuery();

            while (rs.next()) {
                TutorApply tutorApply = new TutorApply();
                tutorApply.setId(rs.getInt("id"));
                tutorApply.setStudentId(rs.getInt("student_id"));
                tutorApply.setProjectId(rs.getInt("project_id"));
                tutorApply.setTutorId(rs.getInt("tutor_id"));
                tutorApply.setApplyReason(rs.getString("apply_reason"));
                tutorApply.setApplyTime(rs.getDate("apply_time"));
                tutorApply.setAuditStatus(rs.getString("audit_status"));
                tutorApply.setAuditOpinion(rs.getString("audit_opinion"));
                tutorApply.setAuditTime(rs.getDate("audit_time"));
                tutorApplies.add(tutorApply);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return tutorApplies;
    }

    public void updateTutorApplyStatus(int applyId, String status, String auditOpinion) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE tutor_apply SET audit_status = ?, audit_opinion = ?, audit_time = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, auditOpinion);
            ps.setDate(3, new java.sql.Date(new Date().getTime()));
            ps.setInt(4, applyId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
