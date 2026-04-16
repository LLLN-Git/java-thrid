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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/systemSetting")
public class SystemSettingServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        UserDAO userDAO = new UserDAO();
        ProjectDAO projectDAO = new ProjectDAO();

        List<User> users = userDAO.getAllUsers();
        List<Project> projects = projectDAO.getAllProjects();

        int tutorCount = 0;
        int studentCount = 0;
        for (User user : users) {
            if ("导师".equals(user.getRole())) {
                tutorCount++;
            }
            if ("学生".equals(user.getRole())) {
                studentCount++;
            }
        }

        List<Map<String, Object>> settings = new ArrayList<>();
        settings.add(buildSetting("系统名称", "大学生创新创业项目管理系统"));
        settings.add(buildSetting("数据库", "innovation_project"));
        settings.add(buildSetting("默认登录方式", "JSP + Servlet + JDBC + MySQL"));
        settings.add(buildSetting("演示模式", "已开启"));
        settings.add(buildSetting("菜单可见角色", "学生 / 导师 / 管理员"));

        request.setAttribute("settings", settings);
        request.setAttribute("userCount", users.size());
        request.setAttribute("projectCount", projects.size());
        request.setAttribute("tutorCount", tutorCount);
        request.setAttribute("studentCount", studentCount);
        request.getRequestDispatcher("pages/systemSetting.jsp").forward(request, response);
    }

    private Map<String, Object> buildSetting(String key, String value) {
        Map<String, Object> item = new HashMap<>();
        item.put("key", key);
        item.put("value", value);
        return item;
    }
}