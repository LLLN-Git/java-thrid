package com.cxcy.servlet;

import com.cxcy.dao.TutorDAO;
import com.cxcy.entity.TutorApply;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;

@WebServlet("/tutorApply")
public class TutorApplyServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        int projectId = Integer.parseInt(request.getParameter("projectId"));
        int tutorId = Integer.parseInt(request.getParameter("tutorId"));
        String applyReason = request.getParameter("applyReason");

        TutorApply tutorApply = new TutorApply();
        tutorApply.setStudentId((Integer) request.getSession().getAttribute("userId"));
        tutorApply.setProjectId(projectId);
        tutorApply.setTutorId(tutorId);
        tutorApply.setApplyReason(applyReason);
        tutorApply.setApplyTime(new Date());
        tutorApply.setAuditStatus("待审核");

        TutorDAO tutorDAO = new TutorDAO();
        tutorDAO.addTutorApply(tutorApply);

        response.sendRedirect("projectList");
    }
}
