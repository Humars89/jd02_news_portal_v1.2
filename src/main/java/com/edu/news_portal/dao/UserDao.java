package com.edu.news_portal.dao;

import com.edu.news_portal.model.User;

public interface UserDao {
    void addUser(User user);
    User getUserByEmail(String email);
    // Добавьте другие методы по мере необходимости, например, update/delete
}
