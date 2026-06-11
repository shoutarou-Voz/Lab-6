package com.poly.dao;

import java.util.List;

import com.poly.entity.Favorite;
import com.poly.entity.Report;
import com.poly.entity.User;

import jakarta.persistence.StoredProcedureQuery;
import jakarta.persistence.TypedQuery;

public class FavoriteDAO extends GenericDAO<Favorite, Long> {
    public FavoriteDAO() { super(Favorite.class); }

    // Bài 2: Tìm user thích một video
    public List<User> findUsersByVideo(String videoId) {
        open();
        TypedQuery<User> query = em.createQuery(
            "SELECT o.user FROM Favorite o WHERE o.video.id = :videoId", User.class);
        query.setParameter("videoId", videoId);
        List<User> list = query.getResultList();
        close();
        return list;
    }

    // Bài 2: Báo cáo tổng hợp theo video
    public List<Report> getFavoriteReport() {
        open();
        String jpql = "SELECT new com.poly.entity.Report(o.video.title, COUNT(o), MAX(o.likeDate), MIN(o.likeDate)) "
                    + "FROM Favorite o GROUP BY o.video.title ORDER BY COUNT(o) DESC";
        TypedQuery<Report> query = em.createQuery(jpql, Report.class);
        List<Report> list = query.getResultList();
        close();
        return list;
    }

    // Bài 4: Stored Procedure
    public List<Report> getReportByYear(int year) {
        open();
        StoredProcedureQuery query = em.createNamedStoredProcedureQuery("Report.favoriteByYear");
        query.setParameter("year", year);
        @SuppressWarnings("unchecked")
        List<Report> list = query.getResultList();
        close();
        return list;
    }
}
