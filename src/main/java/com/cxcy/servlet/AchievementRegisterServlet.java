package com.cxcy.servlet;

import com.cxcy.dao.AchievementDAO;
import com.cxcy.entity.Achievement;
import com.cxcy.util.FileUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/achievementRegister")
public class AchievementRegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Achievement achievement = new Achievement();
        String proofPath = null;

        // 处理表单字段
        achievement.setProjectId(Integer.parseInt(request.getParameter("projectId")));
        achievement.setAchievementType(request.getParameter("achievementType"));
        achievement.setAchievementName(request.getParameter("achievementName"));
        achievement.setAchievementNo(request.getParameter("achievementNo"));

        try {
            if (request.getParameter("publishTime") != null) {
                Date publishTime = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("publishTime"));
                achievement.setPublishTime(publishTime);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        // 处理文件上传
        try {
            jakarta.servlet.http.Part part = request.getPart("proof");
            if (part != null && part.getSize() > 0) {
                proofPath = FileUtil.uploadFile(part, getServletContext().getRealPath("/"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "文件上传失败");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        achievement.setProofPath(proofPath);
        achievement.setRegisterUser((Integer) request.getSession().getAttribute("userId"));
        achievement.setRegisterTime(new Date());
        achievement.setAuditStatus("待审核");

        AchievementDAO achievementDAO = new AchievementDAO();
        achievementDAO.addAchievement(achievement);

        response.sendRedirect("achievementList?projectId=" + achievement.getProjectId());
    }
}
