package com.cxcy.servlet;

import com.cxcy.dao.ProjectDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/projectAudit")
public class ProjectAuditServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int projectId = Integer.parseInt(request.getParameter("projectId"));
        String status = request.getParameter("status");
        String auditOpinion = request.getParameter("auditOpinion");

        ProjectDAO projectDAO = new ProjectDAO();
        projectDAO.updateProjectStatus(projectId, status, auditOpinion);

        response.sendRedirect("projectList");
    }
}
