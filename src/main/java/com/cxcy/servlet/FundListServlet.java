package com.cxcy.servlet;

import com.cxcy.dao.FundDAO;
import com.cxcy.dao.ProjectDAO;
import com.cxcy.entity.FundDetail;
import com.cxcy.entity.Project;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/fundList")
public class FundListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int projectId = Integer.parseInt(request.getParameter("projectId"));

        FundDAO fundDAO = new FundDAO();
        List<FundDetail> fundDetails = fundDAO.getFundDetailsByProjectId(projectId);
        double totalUsage = fundDAO.getTotalFundUsage(projectId);

        ProjectDAO projectDAO = new ProjectDAO();
        Project project = projectDAO.getProjectById(projectId);
        double totalBudget = project.getTotalBudget();
        double remainingBudget = totalBudget - totalUsage;

        request.setAttribute("fundDetails", fundDetails);
        request.setAttribute("projectId", projectId);
        request.setAttribute("totalBudget", totalBudget);
        request.setAttribute("totalUsage", totalUsage);
        request.setAttribute("remainingBudget", remainingBudget);

        request.getRequestDispatcher("pages/fundList.jsp").forward(request, response);
    }
}
