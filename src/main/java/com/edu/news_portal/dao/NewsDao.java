package com.edu.news_portal.dao;

import com.edu.news_portal.model.News;

import java.util.List;

public interface NewsDao {
    void addNews(News news);
    News getNewsById(int id);
    List<News> getAllNews();
    void updateNews(News news);
    // Добавьте другие методы по мере необходимости, например, delete
}
