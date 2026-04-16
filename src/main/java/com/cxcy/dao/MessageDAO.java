package com.cxcy.dao;

import com.cxcy.entity.Message;
import com.cxcy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MessageDAO {
    public void addMessage(Message message) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO message (receive_user_id, message_title, message_content, project_id, send_time, is_read) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, message.getReceiveUserId());
            ps.setString(2, message.getMessageTitle());
            ps.setString(3, message.getMessageContent());
            ps.setInt(4, message.getProjectId() != null ? message.getProjectId() : 0);
            ps.setDate(5, new java.sql.Date(message.getSendTime().getTime()));
            ps.setInt(6, message.getIsRead());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public List<Message> getMessagesByUserId(int userId) {
        List<Message> messages = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM message WHERE receive_user_id = ? ORDER BY send_time DESC";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Message message = new Message();
                message.setId(rs.getInt("id"));
                message.setReceiveUserId(rs.getInt("receive_user_id"));
                message.setMessageTitle(rs.getString("message_title"));
                message.setMessageContent(rs.getString("message_content"));
                message.setProjectId(rs.getInt("project_id"));
                message.setSendTime(rs.getDate("send_time"));
                message.setIsRead(rs.getInt("is_read"));
                messages.add(message);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return messages;
    }

    public void updateMessageReadStatus(int messageId) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE message SET is_read = 1 WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, messageId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    public int getUnreadMessageCount(int userId) {
        int count = 0;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM message WHERE receive_user_id = ? AND is_read = 0";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return count;
    }
}
