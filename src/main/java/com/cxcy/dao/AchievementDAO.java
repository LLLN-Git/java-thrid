package com.cxcy.dao;

import com.cxcy.entity.Achievement;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AchievementDAO {
    public void addAchievement(Achievement achievement) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO achievement (project_id, achievement_type, achievement_name, achievement_no, publish_time, proof_path, register_user, register_time, audit_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, achievement.getProjectId());
            ps.setString(2, achievement.getAchievementType());
            ps.setString(3, achievement.getAchievementName());
            ps.setString(4, achievement.getAchievementNo());
            ps.setDate(5, new java.sql.Date(achievement.getPublishTime().getTime()));
            ps.setString(6, achievement.getProofPath());
            ps.setInt(7, achievement.getRegisterUser());
            ps.setDate(8, new java.sql.Date(achievement.getRegisterTime().getTime()));
            ps.setString(9, achievement.getAuditStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public List<Achievement> getAchievementsByProjectId(int projectId) {
        List<Achievement> achievements = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM achievement WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Achievement achievement = new Achievement();
                achievement.setId(rs.getInt("id"));
                achievement.setProjectId(rs.getInt("project_id"));
                achievement.setAchievementType(rs.getString("achievement_type"));
                achievement.setAchievementName(rs.getString("achievement_name"));
                achievement.setAchievementNo(rs.getString("achievement_no"));
                achievement.setPublishTime(rs.getDate("publish_time"));
                achievement.setProofPath(rs.getString("proof_path"));
                achievement.setRegisterUser(rs.getInt("register_user"));
                achievement.setRegisterTime(rs.getDate("register_time"));
                achievement.setAuditStatus(rs.getString("audit_status"));
                achievements.add(achievement);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return achievements;
    }

    public void updateAchievementStatus(int achievementId, String status) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE achievement SET audit_status = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, achievementId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
