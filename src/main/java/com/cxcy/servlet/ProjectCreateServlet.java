package com.cxcy.servlet;

import com.cxcy.dao.ProjectDAO;
import com.cxcy.entity.Project;
import com.cxcy.util.FileUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/projectCreate")
public class ProjectCreateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Project project = new Project();
        String proposalPath = null;

        // 处理表单字段
        project.setProjectName(request.getParameter("projectName"));
        project.setProjectType(request.getParameter("projectType"));
        project.setTotalBudget(Double.parseDouble(request.getParameter("totalBudget")));

        // 处理文件上传
        try {
            jakarta.servlet.http.Part part = request.getPart("proposal");
            if (part != null && part.getSize() > 0) {
                proposalPath = FileUtil.uploadFile(part, getServletContext().getRealPath("/"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "文件上传失败");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        project.setProjectNo("PROJECT_" + System.currentTimeMillis());
        project.setLeaderId((Integer) request.getSession().getAttribute("userId"));
        project.setStatus("待提交");
        project.setProposalPath(proposalPath);
        project.setCreateTime(new Date());

        ProjectDAO projectDAO = new ProjectDAO();
        projectDAO.addProject(project);

        response.sendRedirect("projectList");
    }
}
