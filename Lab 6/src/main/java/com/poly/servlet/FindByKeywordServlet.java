package com.poly.servlet;

import com.poly.dao.VideoDAO;
import com.poly.entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/find-by-keyword")
public class FindByKeywordServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        if (keyword != null && !keyword.trim().isEmpty()) {
            VideoDAO dao = new VideoDAO();
            List<Video> videos = dao.findVideosByKeyword(keyword);
            req.setAttribute("videos", videos);
            req.setAttribute("title", "Video có title chứa: " + keyword);
        }
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}