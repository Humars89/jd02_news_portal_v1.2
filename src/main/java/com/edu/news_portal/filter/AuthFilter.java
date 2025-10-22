package com.edu.news_portal.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = "/*")
public class AuthFilter implements Filter {

    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
        HttpSession session = httpRequest.getSession(false);

        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();

        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        boolean isLoginRequest = requestURI.startsWith(contextPath + "/login");
        boolean isRegisterRequest = requestURI.startsWith(contextPath + "/register");
        boolean isFrontControllerRequest = requestURI.startsWith(contextPath + "/Controller/home") || requestURI.startsWith(contextPath + "/Controller/");

        if (isLoginRequest || isRegisterRequest || requestURI.equals(contextPath + "/") || requestURI.equals(contextPath + "/index.jsp") || requestURI.matches(".*\\.(css|js|jpg|png|gif|ico)$")) {
            filterChain.doFilter(servletRequest, servletResponse);
        } else if (isLoggedIn) {
            filterChain.doFilter(servletRequest, servletResponse);
        } else {
            httpResponse.sendRedirect(contextPath + "/Controller/login");
        }
    }

    @Override
    public void destroy() {
    }
}
