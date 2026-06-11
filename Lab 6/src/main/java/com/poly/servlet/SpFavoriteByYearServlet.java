package com.poly.servlet;

import com.poly.dao.FavoriteDAO;
import com.poly.entity.Report;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/sp-favorite-by-year")
public class SpFavoriteByYearServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int year = Integer.parseInt(req.getParameter("year"));
            FavoriteDAO dao = new FavoriteDAO();
            List<Report> reports = dao.getReportByYear(year);
            req.setAttribute("reports", reports);
            req.setAttribute("title", "Thống kê lượt thích theo năm " + year + " (Stored Procedure)");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Năm không hợp lệ");
        }
        req.getRequestDispatcher("/report.jsp").forward(req, resp);
    }
}