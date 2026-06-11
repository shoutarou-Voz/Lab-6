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

@WebServlet("/show-by-favorite")
public class ShowByFavoriteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        boolean hasFavorite = "has".equals(type);
        VideoDAO dao = new VideoDAO();
        List<Video> videos = dao.findVideosByFavorite(hasFavorite);
        req.setAttribute("videos", videos);
        req.setAttribute("title", hasFavorite ? "Video CÓ yêu thích" : "Video KHÔNG có yêu thích");
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}