package com.edu.news_portal.dao.impl;

import com.edu.news_portal.dao.NewsDao;
import com.edu.news_portal.model.News;
import com.edu.news_portal.util.MockData;

import java.util.List;

public class NewsDaoImpl implements NewsDao {

    @Override
    public void addNews(News news) {
        MockData.addNews(news);
    }

    @Override
    public News getNewsById(int id) {
        return MockData.getNewsById(id);
    }

    @Override
    public List<News> getAllNews() {
        return MockData.MOCK_NEWS;
    }

    @Override
    public void updateNews(News news) {
        MockData.updateNews(news);
    }
}
