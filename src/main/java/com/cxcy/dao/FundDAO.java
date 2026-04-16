package com.cxcy.dao;

import com.cxcy.entity.FundDetail;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FundDAO {
    public void addFundDetail(FundDetail fundDetail) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO fund_detail (project_id, use_date, fund_purpose, use_amount, voucher_path, register_user, register_time, audit_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, fundDetail.getProjectId());
            ps.setDate(2, new java.sql.Date(fundDetail.getUseDate().getTime()));
            ps.setString(3, fundDetail.getFundPurpose());
            ps.setDouble(4, fundDetail.getUseAmount());
            ps.setString(5, fundDetail.getVoucherPath());
            ps.setInt(6, fundDetail.getRegisterUser());
            ps.setDate(7, new java.sql.Date(fundDetail.getRegisterTime().getTime()));
            ps.setString(8, fundDetail.getAuditStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public List<FundDetail> getFundDetailsByProjectId(int projectId) {
        List<FundDetail> fundDetails = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM fund_detail WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            while (rs.next()) {
                FundDetail fundDetail = new FundDetail();
                fundDetail.setId(rs.getInt("id"));
                fundDetail.setProjectId(rs.getInt("project_id"));
                fundDetail.setUseDate(rs.getDate("use_date"));
                fundDetail.setFundPurpose(rs.getString("fund_purpose"));
                fundDetail.setUseAmount(rs.getDouble("use_amount"));
                fundDetail.setVoucherPath(rs.getString("voucher_path"));
                fundDetail.setRegisterUser(rs.getInt("register_user"));
                fundDetail.setRegisterTime(rs.getDate("register_time"));
                fundDetail.setAuditStatus(rs.getString("audit_status"));
                fundDetails.add(fundDetail);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return fundDetails;
    }

    public double getTotalFundUsage(int projectId) {
        double totalUsage = 0;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT SUM(use_amount) FROM fund_detail WHERE project_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            rs = ps.executeQuery();

            if (rs.next()) {
                totalUsage = rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return totalUsage;
    }

    public void updateFundDetailStatus(int fundDetailId, String status) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE fund_detail SET audit_status = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, fundDetailId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
