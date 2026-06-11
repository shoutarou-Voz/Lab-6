package com.poly.dao;

import com.poly.entity.User;

import jakarta.persistence.TypedQuery;

public class UserDAO extends GenericDAO<User, String> {
    public UserDAO() {
        super(User.class);
    }

    public User findByEmail(String email) {
        open();
        TypedQuery<User> query = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class);
        query.setParameter("email", email);
        User user = null;
        try {
            user = query.getSingleResult();
        } catch (Exception e) {}
        close();
        return user;
    }
}