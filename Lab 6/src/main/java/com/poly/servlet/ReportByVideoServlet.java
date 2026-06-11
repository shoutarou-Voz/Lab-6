package com.poly.servlet;

import java.io.IOException;
import java.util.List;

import com.poly.dao.FavoriteDAO;
import com.poly.entity.Report;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/report-by-video")
public class ReportByVideoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        FavoriteDAO dao = new FavoriteDAO();
        List<Report> reports = dao.getFavoriteReport();
        req.setAttribute("reports", reports);
        req.setAttribute("title", "Báo cáo tổng hợp lượt thích theo video");
        req.getRequestDispatcher("/report.jsp").forward(req, resp);
    }
}