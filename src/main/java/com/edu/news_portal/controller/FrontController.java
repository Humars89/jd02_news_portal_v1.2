package com.edu.news_portal.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FrontController", urlPatterns = {"/Controller/*"})
public class FrontController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        String destination = "/index.jsp";

        boolean isLoggedIn = request.getSession(false) != null && request.getSession(false).getAttribute("user") != null;

        if (path != null) {
            switch (path) {
                case "/login":
                    if (isLoggedIn) {
                        response.sendRedirect(request.getContextPath() + "/Controller/news");
                        return;
                    }
                    destination = "/login.jsp";
                    break;
                case "/register":
                    if (isLoggedIn) {
                        response.sendRedirect(request.getContextPath() + "/Controller/news");
                        return;
                    }
                    destination = "/register.jsp";
                    break;
                case "/home":
                case "/":
                    destination = "/index.jsp";
                    break;
                case "/news":
                    destination = "/news.jsp";
                    break;
                case "/news/view":
                    destination = "/newsView.jsp";
                    break;
                case "/news/edit":
                    destination = "/newsEdit.jsp";
                    break;
                default:
                    destination = "/error.jsp";
                    break;
            }
        }
        request.getRequestDispatcher(destination).forward(request, response);
    }
}
