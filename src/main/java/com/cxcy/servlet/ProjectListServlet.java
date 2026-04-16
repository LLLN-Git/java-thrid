package com.cxcy.servlet;

import com.cxcy.dao.ProjectDAO;
import com.cxcy.dao.UserDAO;
import com.cxcy.entity.Project;
import com.cxcy.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/projectList")
public class ProjectListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int userId = (Integer) request.getSession().getAttribute("userId");
        String role = (String) request.getSession().getAttribute("role");

        ProjectDAO projectDAO = new ProjectDAO();
        List<Project> projects;

        if ("学生".equals(role)) {
            projects = projectDAO.getProjectsByLeaderId(userId);
        } else if ("导师".equals(role)) {
            projects = projectDAO.getProjectsByTutorId(userId);
        } else {
            projects = projectDAO.getAllProjects();
        }

        UserDAO userDAO = new UserDAO();
        for (Project project : projects) {
            User leader = userDAO.getUserById(project.getLeaderId());
            if (leader != null) {
                project.setLeaderName(leader.getName());
            }

            Integer tutorId = project.getTutorId();
            if (tutorId != null && tutorId > 0) {
                User tutor = userDAO.getUserById(tutorId);
                if (tutor != null) {
                    project.setTutorName(tutor.getName());
                }
            }
        }

        request.setAttribute("projects", projects);
        request.getRequestDispatcher("pages/projectList.jsp").forward(request, response);
    }
}
