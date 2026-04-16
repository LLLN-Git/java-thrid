package com.cxcy.servlet;

import com.cxcy.dao.FundDAO;
import com.cxcy.entity.FundDetail;
import com.cxcy.util.FileUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/fundDetailAdd")
public class FundDetailAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        FundDetail fundDetail = new FundDetail();
        String voucherPath = null;

        // 处理表单字段
        fundDetail.setProjectId(Integer.parseInt(request.getParameter("projectId")));
        fundDetail.setFundPurpose(request.getParameter("fundPurpose"));
        fundDetail.setUseAmount(Double.parseDouble(request.getParameter("useAmount")));

        try {
            if (request.getParameter("useDate") != null) {
                Date useDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("useDate"));
                fundDetail.setUseDate(useDate);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        // 处理文件上传
        try {
            jakarta.servlet.http.Part part = request.getPart("voucher");
            if (part != null && part.getSize() > 0) {
                voucherPath = FileUtil.uploadFile(part, getServletContext().getRealPath("/"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "文件上传失败");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        fundDetail.setVoucherPath(voucherPath);
        fundDetail.setRegisterUser((Integer) request.getSession().getAttribute("userId"));
        fundDetail.setRegisterTime(new Date());
        fundDetail.setAuditStatus("待审核");

        FundDAO fundDAO = new FundDAO();
        fundDAO.addFundDetail(fundDetail);

        response.sendRedirect("fundList?projectId=" + fundDetail.getProjectId());
    }
}
