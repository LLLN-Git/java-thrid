package com.cxcy.servlet;

import com.cxcy.dao.MidtermDAO;
import com.cxcy.entity.MidtermCheck;
import com.cxcy.util.FileUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/midtermSubmit")
public class MidtermSubmitServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        MidtermCheck midtermCheck = new MidtermCheck();
        String midtermReportPath = null;

        // 处理表单字段
        midtermCheck.setProjectId(Integer.parseInt(request.getParameter("projectId")));
        midtermCheck.setFundUsage(request.getParameter("fundUsage"));
        midtermCheck.setStageAchievementDesc(request.getParameter("stageAchievementDesc"));

        // 处理文件上传
        try {
            jakarta.servlet.http.Part part = request.getPart("midtermReport");
            if (part != null && part.getSize() > 0) {
                midtermReportPath = FileUtil.uploadFile(part, getServletContext().getRealPath("/"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "文件上传失败");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        midtermCheck.setMidtermReportPath(midtermReportPath);
        midtermCheck.setSubmitTime(new Date());
        midtermCheck.setAuditStatus("待审核");

        MidtermDAO midtermDAO = new MidtermDAO();
        midtermDAO.addMidtermCheck(midtermCheck);

        response.sendRedirect("projectList");
    }
}
