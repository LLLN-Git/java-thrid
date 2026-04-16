package com.cxcy.dao;

import com.cxcy.entity.ProjectTeam;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProjectTeamDAO {
    public void addProjectTeam(ProjectTeam projectTeam) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO project_team (project_id, student_id, team_role) VALUES (?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectTeam.getProjectId());
            ps.setInt(2, projectTeam.getStudentId());
            ps.setString(3, projectTeam.getTeamRole());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public List<ProjectTeam> getProjectTeamsByProjectId(int projectId) {
        List<ProjectTeam> projectTeams = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM project_team WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            while (rs.next()) {
                ProjectTeam projectTeam = new ProjectTeam();
                projectTeam.setId(rs.getInt("id"));
                projectTeam.setProjectId(rs.getInt("project_id"));
                projectTeam.setStudentId(rs.getInt("student_id"));
                projectTeam.setTeamRole(rs.getString("team_role"));
                projectTeams.add(projectTeam);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return projectTeams;
    }
}
