package com.poly.servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.poly.dao.VideoDAO;
import com.poly.entity.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/named-query-demo")
public class NamedQueryDemoServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        VideoDAO dao = new VideoDAO();
        List<Video> videos = new ArrayList<>();

        try {
            if ("keyword".equals(action)) {
                String keyword = req.getParameter("keyword");
                videos = dao.findByKeywordNamed(keyword);
                req.setAttribute("title", "NamedQuery - Tìm theo keyword: " + keyword);
            } else if ("user".equals(action)) {
                String userId = req.getParameter("userId");
                videos = dao.findByUserNamed(userId);
                req.setAttribute("title", "NamedQuery - User: " + userId);
            } else if ("range".equals(action)) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date min = sdf.parse(req.getParameter("minDate"));
                Date max = sdf.parse(req.getParameter("maxDate"));
                videos = dao.findInRangeNamed(min, max);
                req.setAttribute("title", "NamedQuery - Trong khoảng " + req.getParameter("minDate") + " đến " + req.getParameter("maxDate"));
            } else if ("months".equals(action)) {
                String[] monthStrs = req.getParameterValues("months");
                List<Integer> months = new ArrayList<>();
                if (monthStrs != null) {
                    for (String m : monthStrs) {
                        if (m != null && !m.isBlank()) {
                            months.add(Integer.parseInt(m));
                        }
                    }
                }
                videos = dao.findInMonthsNamed(months);
                req.setAttribute("title", "NamedQuery - Tháng: " + months);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
        }
        req.setAttribute("videos", videos);
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}
