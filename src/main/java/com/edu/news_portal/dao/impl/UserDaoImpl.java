package com.edu.news_portal.dao.impl;

import com.edu.news_portal.dao.UserDao;
import com.edu.news_portal.model.User;
import com.edu.news_portal.util.MockData;

public class UserDaoImpl implements UserDao {

    @Override
    public void addUser(User user) {
        MockData.addUser(user.getEmail(), user.getPassword());
    }

    @Override
    public User getUserByEmail(String email) {
        return MockData.getUserByEmail(email);
    }
}
