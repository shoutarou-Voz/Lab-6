package com.poly.servlet;

import java.io.IOException;
import java.util.List;

import com.poly.dao.VideoDAO;
import com.poly.entity.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/find-by-user")
public class FindByUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String userId = req.getParameter("userId");
        if (userId != null && !userId.trim().isEmpty()) {
            VideoDAO dao = new VideoDAO();
            List<Video> videos = dao.findFavoritesByUser(userId);
            req.setAttribute("videos", videos);
            req.setAttribute("title", "Kết quả tìm video yêu thích của user: " + userId);
        }
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}