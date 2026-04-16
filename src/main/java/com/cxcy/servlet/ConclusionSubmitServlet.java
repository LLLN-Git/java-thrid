package com.cxcy.servlet;

import com.cxcy.dao.ConclusionDAO;
import com.cxcy.entity.ConclusionCheck;
import com.cxcy.util.FileUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/conclusionSubmit")
public class ConclusionSubmitServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        ConclusionCheck conclusionCheck = new ConclusionCheck();
        String conclusionReportPath = null;
        String fundFinalPath = null;

        // 处理表单字段
        conclusionCheck.setProjectId(Integer.parseInt(request.getParameter("projectId")));
        conclusionCheck.setAchievementList(request.getParameter("achievementList"));

        // 处理文件上传
        try {
            jakarta.servlet.http.Part part1 = request.getPart("conclusionReport");
            if (part1 != null && part1.getSize() > 0) {
                conclusionReportPath = FileUtil.uploadFile(part1, getServletContext().getRealPath("/"));
            }

            jakarta.servlet.http.Part part2 = request.getPart("fundFinal");
            if (part2 != null && part2.getSize() > 0) {
                fundFinalPath = FileUtil.uploadFile(part2, getServletContext().getRealPath("/"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "文件上传失败");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        conclusionCheck.setConclusionReportPath(conclusionReportPath);
        conclusionCheck.setFundFinalPath(fundFinalPath);
        conclusionCheck.setSubmitTime(new Date());
        conclusionCheck.setAuditStatus("待审核");

        ConclusionDAO conclusionDAO = new ConclusionDAO();
        conclusionDAO.addConclusionCheck(conclusionCheck);

        response.sendRedirect("projectList");
    }
}
