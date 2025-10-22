package com.edu.news_portal.servlet;

import com.edu.news_portal.dao.NewsDao;
import com.edu.news_portal.dao.impl.NewsDaoImpl;
import com.edu.news_portal.model.News;
import com.edu.news_portal.util.MockData;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet(name = "NewsServlet", urlPatterns = {"/news", "/news/view", "/news/edit"})
public class NewsServlet extends HttpServlet {

    private NewsDao newsDao;

    @Override
    public void init() throws ServletException {
        super.init();
        newsDao = new NewsDaoImpl(); // В реальном приложении здесь будет внедрение зависимостей
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        String action = request.getParameter("action");

        if (path.equals("/news")) {
            List<News> newsList = newsDao.getAllNews();
            request.setAttribute("newsList", newsList);
            request.getRequestDispatcher("/news.jsp").forward(request, response);
        } else if (path.equals("/news/view")) {
            int newsId = Integer.parseInt(request.getParameter("id"));
            News news = newsDao.getNewsById(newsId);
            request.setAttribute("news", news);
            request.getRequestDispatcher("/newsView.jsp").forward(request, response);
        } else if (path.equals("/news/edit")) {
            if ("create".equals(action)) {
                request.setAttribute("title", "Добавление новости");
                request.getRequestDispatcher("/newsEdit.jsp").forward(request, response);
            } else if (request.getParameter("id") != null) {
                int newsId = Integer.parseInt(request.getParameter("id"));
                News news = newsDao.getNewsById(newsId);
                request.setAttribute("news", news);
                request.setAttribute("title", "Редактирование новости");
                request.getRequestDispatcher("/newsEdit.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неверный запрос для редактирования новости.");
            }
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/news/edit")) {
            String idParam = request.getParameter("id");
            String title = request.getParameter("title");
            String brief = request.getParameter("brief");
            String content = request.getParameter("content");

            if (idParam != null && !idParam.isEmpty()) {
                int id = Integer.parseInt(idParam);
                News existingNews = newsDao.getNewsById(id);
                if (existingNews != null) {
                    existingNews.setTitle(title);
                    existingNews.setBrief(brief);
                    existingNews.setContent(content);
                    newsDao.updateNews(existingNews);
                }
            } else {
                News newNews = new News(MockData.generateNewsId(), title, new Date(), brief, content);
                newsDao.addNews(newNews);
            }
            response.sendRedirect(request.getContextPath() + "/Controller/news");
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
