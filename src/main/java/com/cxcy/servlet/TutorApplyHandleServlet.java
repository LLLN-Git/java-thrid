package com.cxcy.servlet;

import com.cxcy.dao.ProjectDAO;
import com.cxcy.dao.TutorDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/tutorApplyHandle")
public class TutorApplyHandleServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int applyId = Integer.parseInt(request.getParameter("applyId"));
        int projectId = Integer.parseInt(request.getParameter("projectId"));
        int tutorId = Integer.parseInt(request.getParameter("tutorId"));
        String status = request.getParameter("status");
        String auditOpinion = request.getParameter("auditOpinion");

        TutorDAO tutorDAO = new TutorDAO();
        tutorDAO.updateTutorApplyStatus(applyId, status, auditOpinion);

        if ("通过".equals(status)) {
            ProjectDAO projectDAO = new ProjectDAO();
            projectDAO.updateProjectTutor(projectId, tutorId);
        }

        response.sendRedirect("projectList");
    }
}
