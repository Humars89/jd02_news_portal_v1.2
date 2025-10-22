package com.edu.news_portal.util;

import com.edu.news_portal.model.News;
import com.edu.news_portal.model.User;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MockData {

    public static final List<News> MOCK_NEWS = new ArrayList<>();
    public static final Map<String, User> MOCK_USERS = new HashMap<>();
    private static int nextNewsId = 1;
    private static int nextUserId = 1;

    static {
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 1: Заголовок первой новости", new Date(), "Краткое описание первой новости.", "Полный текст первой новости. Это заглушка."));
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 2: Важное событие", new Date(), "Краткое описание второго важного события.", "Полный текст второго важного события. Это заглушка."));
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 3: Спортивные достижения", new Date(), "Краткое описание спортивных достижений.", "Полный текст о спортивных достижениях. Это заглушка."));
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 4: Технологические инновации", new Date(), "Краткое описание технологических инноваций.", "Полный текст о технологических инновациях. Это заглушка."));
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 5: Культурные события", new Date(), "Краткое описание культурных событий.", "Полный текст о культурных событиях. Это заглушка."));
        MOCK_NEWS.add(new News(generateNewsId(), "Новость 6: Экономический обзор", new Date(), "Краткое описание экономического обзора.", "Полный текст экономического обзора. Это заглушка."));

        addUser("admin@example.com", "password");
        addUser("user@example.com", "password");
    }

    public static int generateNewsId() {
        return nextNewsId++;
    }

    public static int generateUserId() {
        return nextUserId++;
    }

    public static void addUser(String email, String password) {
        MOCK_USERS.put(email, new User(generateUserId(), email, String.valueOf(password.hashCode())));
    }

    public static News getNewsById(int id) {
        return MOCK_NEWS.stream().filter(news -> news.getId() == id).findFirst().orElse(null);
    }

    public static User getUserByEmail(String email) {
        return MOCK_USERS.get(email);
    }

    public static void updateNews(News updatedNews) {
        for (int i = 0; i < MOCK_NEWS.size(); i++) {
            if (MOCK_NEWS.get(i).getId() == updatedNews.getId()) {
                MOCK_NEWS.set(i, updatedNews);
                return;
            }
        }
    }

    public static void addNews(News newNews) {
        MOCK_NEWS.add(newNews);
    }
}
