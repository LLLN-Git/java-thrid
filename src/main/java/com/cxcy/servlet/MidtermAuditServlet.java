package com.cxcy.servlet;

import com.cxcy.dao.MidtermDAO;
import com.cxcy.dao.ProjectDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/midtermAudit")
public class MidtermAuditServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int projectId = Integer.parseInt(request.getParameter("projectId"));
        String status = request.getParameter("status");
        String auditOpinion = request.getParameter("auditOpinion");

        MidtermDAO midtermDAO = new MidtermDAO();
        midtermDAO.updateMidtermCheckStatus(projectId, status, auditOpinion);

        if ("通过".equals(status)) {
            ProjectDAO projectDAO = new ProjectDAO();
            projectDAO.updateProjectStatus(projectId, "中期通过", auditOpinion);
        }

        response.sendRedirect("projectList");
    }
}
