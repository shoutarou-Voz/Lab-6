package com.poly.dao;

import java.util.Date;
import java.util.List;

import com.poly.entity.Video;

import jakarta.persistence.TypedQuery;

public class VideoDAO extends GenericDAO<Video, String> {
    public VideoDAO() { super(Video.class); }

    // Bài 2: Tìm video yêu thích theo user
    public List<Video> findFavoritesByUser(String userId) {
        open();
        TypedQuery<Video> query = em.createQuery(
            "SELECT o.video FROM Favorite o WHERE o.user.id = :id", Video.class);
        query.setParameter("id", userId);
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    // Bài 2: Tìm video theo keyword trong title
    public List<Video> findVideosByKeyword(String keyword) {
        open();
        String jpql = "SELECT DISTINCT o.video FROM Favorite o WHERE o.video.title LIKE :keyword";
        TypedQuery<Video> query = em.createQuery(jpql, Video.class);
        query.setParameter("keyword", "%" + keyword.trim() + "%");
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    // Bài 2: Video có / không có favorite
    public List<Video> findVideosByFavorite(boolean hasFavorite) {
        open();
        String jpql = hasFavorite
                ? "SELECT o FROM Video o WHERE o.favorites IS NOT EMPTY"
                : "SELECT o FROM Video o WHERE o.favorites IS EMPTY";
        TypedQuery<Video> query = em.createQuery(jpql, Video.class);
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    // Bài 3: Sử dụng NamedQuery
    public List<Video> findByKeywordNamed(String keyword) {
        open();
        TypedQuery<Video> query = em.createNamedQuery("Video.findByKeyword", Video.class);
        query.setParameter("keyword", "%" + keyword.trim() + "%");
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    public List<Video> findByUserNamed(String userId) {
        open();
        TypedQuery<Video> query = em.createNamedQuery("Video.findByUser", Video.class);
        query.setParameter("id", userId);
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    public List<Video> findInRangeNamed(Date min, Date max) {
        open();
        TypedQuery<Video> query = em.createNamedQuery("Video.findInRange", Video.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    public List<Video> findInMonthsNamed(List<Integer> months) {
        open();
        TypedQuery<Video> query = em.createNamedQuery("Video.findInMonths", Video.class);
        query.setParameter("months", months);
        List<Video> list = query.getResultList();
        close();
        return list;
    }

    // Bài 4: Native SQL random 10 video
    public List<Video> findRandom10() {
        open();
        TypedQuery<Video> query = em.createNamedQuery("Video.random10", Video.class);
        List<Video> list = query.getResultList();
        close();
        return list;
    }
}
