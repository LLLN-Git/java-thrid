package com.cxcy.servlet;

import com.cxcy.dao.MessageDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/messageRead")
public class MessageReadServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int messageId = Integer.parseInt(request.getParameter("messageId"));

        MessageDAO messageDAO = new MessageDAO();
        messageDAO.updateMessageReadStatus(messageId);

        response.sendRedirect("messageList");
    }
}
