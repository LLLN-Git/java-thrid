package com.cxcy.dao;

import com.cxcy.entity.Project;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ProjectDAO {
    public void addProject(Project project) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return;
            }
            String sql = "INSERT INTO project (project_no, project_name, project_type, leader_id, tutor_id, status, proposal_path, total_budget, create_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, project.getProjectNo());
            ps.setString(2, project.getProjectName());
            ps.setString(3, project.getProjectType());
            ps.setInt(4, project.getLeaderId());
            ps.setInt(5, project.getTutorId() != null ? project.getTutorId() : 0);
            ps.setString(6, project.getStatus());
            ps.setString(7, project.getProposalPath());
            ps.setDouble(8, project.getTotalBudget());
            ps.setDate(9, new java.sql.Date(project.getCreateTime().getTime()));
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public Project getProjectById(int id) {
        Project project = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return project;
            }
            String sql = "SELECT * FROM project WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                project = new Project();
                project.setId(rs.getInt("id"));
                project.setProjectNo(rs.getString("project_no"));
                project.setProjectName(rs.getString("project_name"));
                project.setProjectType(rs.getString("project_type"));
                project.setLeaderId(rs.getInt("leader_id"));
                project.setTutorId(rs.getInt("tutor_id"));
                project.setStatus(rs.getString("status"));
                project.setProposalPath(rs.getString("proposal_path"));
                project.setTotalBudget(rs.getDouble("total_budget"));
                project.setCreateTime(rs.getDate("create_time"));
                project.setAuditTime(rs.getDate("audit_time"));
                project.setAuditOpinion(rs.getString("audit_opinion"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return project;
    }

    public List<Project> getProjectsByLeaderId(int leaderId) {
        List<Project> projects = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return projects;
            }
            String sql = "SELECT * FROM project WHERE leader_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, leaderId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setProjectNo(rs.getString("project_no"));
                project.setProjectName(rs.getString("project_name"));
                project.setProjectType(rs.getString("project_type"));
                project.setLeaderId(rs.getInt("leader_id"));
                project.setTutorId(rs.getInt("tutor_id"));
                project.setStatus(rs.getString("status"));
                project.setProposalPath(rs.getString("proposal_path"));
                project.setTotalBudget(rs.getDouble("total_budget"));
                project.setCreateTime(rs.getDate("create_time"));
                project.setAuditTime(rs.getDate("audit_time"));
                project.setAuditOpinion(rs.getString("audit_opinion"));
                projects.add(project);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return projects;
    }

    public List<Project> getProjectsByTutorId(int tutorId) {
        List<Project> projects = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return projects;
            }
            String sql = "SELECT * FROM project WHERE tutor_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, tutorId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setProjectNo(rs.getString("project_no"));
                project.setProjectName(rs.getString("project_name"));
                project.setProjectType(rs.getString("project_type"));
                project.setLeaderId(rs.getInt("leader_id"));
                project.setTutorId(rs.getInt("tutor_id"));
                project.setStatus(rs.getString("status"));
                project.setProposalPath(rs.getString("proposal_path"));
                project.setTotalBudget(rs.getDouble("total_budget"));
                project.setCreateTime(rs.getDate("create_time"));
                project.setAuditTime(rs.getDate("audit_time"));
                project.setAuditOpinion(rs.getString("audit_opinion"));
                projects.add(project);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return projects;
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return projects;
            }
            String sql = "SELECT * FROM project";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setProjectNo(rs.getString("project_no"));
                project.setProjectName(rs.getString("project_name"));
                project.setProjectType(rs.getString("project_type"));
                project.setLeaderId(rs.getInt("leader_id"));
                project.setTutorId(rs.getInt("tutor_id"));
                project.setStatus(rs.getString("status"));
                project.setProposalPath(rs.getString("proposal_path"));
                project.setTotalBudget(rs.getDouble("total_budget"));
                project.setCreateTime(rs.getDate("create_time"));
                project.setAuditTime(rs.getDate("audit_time"));
                project.setAuditOpinion(rs.getString("audit_opinion"));
                projects.add(project);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return projects;
    }

    public void updateProjectStatus(int projectId, String status, String auditOpinion) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return;
            }
            String sql = "UPDATE project SET status = ?, audit_opinion = ?, audit_time = ? WHERE id = ?";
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

    public void updateProjectTutor(int projectId, int tutorId) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            if (conn == null) {
                return;
            }
            String sql = "UPDATE project SET tutor_id = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, tutorId);
            ps.setInt(2, projectId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
