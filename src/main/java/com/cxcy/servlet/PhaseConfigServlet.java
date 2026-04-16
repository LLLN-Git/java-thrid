package com.cxcy.servlet;

import com.cxcy.dao.ProjectDAO;
import com.cxcy.entity.Project;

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

@WebServlet("/phaseConfig")
public class PhaseConfigServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ProjectDAO projectDAO = new ProjectDAO();
        List<Project> projects = projectDAO.getAllProjects();

        List<Map<String, Object>> phaseConfigs = new ArrayList<>();
        phaseConfigs.add(buildPhase("立项阶段", "项目立项、提交申请、等待导师或管理员审核", countProjects(projects, "待提交", "待审核", "立项通过")));
        phaseConfigs.add(buildPhase("中期阶段", "中期检查材料提交与审核", countProjects(projects, "中期待审核", "中期通过")));
        phaseConfigs.add(buildPhase("结题阶段", "结题材料提交与审核", countProjects(projects, "结题待审核", "结题通过")));
        phaseConfigs.add(buildPhase("成果登记", "项目成果与证明材料登记", countProjects(projects, "待审核", "已登记")));

        request.setAttribute("phaseConfigs", phaseConfigs);
        request.setAttribute("projectTotal", projects.size());
        request.getRequestDispatcher("pages/phaseConfig.jsp").forward(request, response);
    }

    private Map<String, Object> buildPhase(String name, String description, int projectCount) {
        Map<String, Object> item = new HashMap<>();
        item.put("name", name);
        item.put("description", description);
        item.put("projectCount", projectCount);
        return item;
    }

    private int countProjects(List<Project> projects, String... statuses) {
        int count = 0;
        for (Project project : projects) {
            if (project == null || project.getStatus() == null) {
                continue;
            }
            for (String status : statuses) {
                if (status.equals(project.getStatus())) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}