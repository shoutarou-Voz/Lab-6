package com.poly.servlet;

import com.poly.dao.FavoriteDAO;
import com.poly.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/find-users-by-video")
public class FindUsersByVideoServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String videoId = req.getParameter("videoId");
        if (videoId != null && !videoId.trim().isEmpty()) {
            FavoriteDAO dao = new FavoriteDAO();
            List<User> users = dao.findUsersByVideo(videoId);
            req.setAttribute("users", users);
            req.setAttribute("title", "Người dùng thích video: " + videoId);
        }
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}