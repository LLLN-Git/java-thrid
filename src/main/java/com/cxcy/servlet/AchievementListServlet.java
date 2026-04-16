package com.cxcy.servlet;

import com.cxcy.dao.AchievementDAO;
import com.cxcy.entity.Achievement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/achievementList")
public class AchievementListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int projectId = Integer.parseInt(request.getParameter("projectId"));

        AchievementDAO achievementDAO = new AchievementDAO();
        List<Achievement> achievements = achievementDAO.getAchievementsByProjectId(projectId);

        request.setAttribute("achievements", achievements);
        request.setAttribute("projectId", projectId);
        request.getRequestDispatcher("pages/achievementList.jsp").forward(request, response);
    }
}
