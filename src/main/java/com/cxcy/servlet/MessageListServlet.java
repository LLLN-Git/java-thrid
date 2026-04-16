package com.cxcy.servlet;

import com.cxcy.dao.MessageDAO;
import com.cxcy.entity.Message;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/messageList")
public class MessageListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int userId = (Integer) request.getSession().getAttribute("userId");

        MessageDAO messageDAO = new MessageDAO();
        List<Message> messages = messageDAO.getMessagesByUserId(userId);

        request.setAttribute("messages", messages);
        request.getRequestDispatcher("pages/messageList.jsp").forward(request, response);
    }
}
