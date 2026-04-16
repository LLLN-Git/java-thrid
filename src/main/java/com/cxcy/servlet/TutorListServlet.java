package com.cxcy.servlet;

import com.cxcy.dao.UserDAO;
import com.cxcy.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/tutorList")
public class TutorListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UserDAO userDAO = new UserDAO();
        List<User> tutors = userDAO.getTutors();

        request.setAttribute("tutors", tutors);
        request.getRequestDispatcher("pages/tutorList.jsp").forward(request, response);
    }
}
