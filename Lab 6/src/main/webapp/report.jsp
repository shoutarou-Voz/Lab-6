<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Báo cáo thống kê</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="assets/css/style/style.css">
</head>
<body>
<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <div class="text-uppercase small text-muted">Báo cáo tổng hợp</div>
            <h2 class="fw-bold mb-0">${title}</h2>
        </div>
        <a href="index.jsp" class="btn btn-outline-secondary">← Trang chủ</a>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-danger shadow-sm">${error}</div>
    </c:if>

    <c:if test="${not empty reports}">
        <div class="card app-card">
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead>
                            <tr>
                                <th>Video Title</th>
                                <th class="text-center">Số lượt thích</th>
                                <th>Mới nhất</th>
                                <th>Cũ nhất</th>
                            </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="r" items="${reports}">
                            <tr>
                                <td class="fw-semibold">${r.groupName}</td>
                                <td class="text-center">${r.likes}</td>
                                <td><fmt:formatDate value="${r.newest}" pattern="dd/MM/yyyy"/></td>
                                <td><fmt:formatDate value="${r.oldest}" pattern="dd/MM/yyyy"/></td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </c:if>

    <c:if test="${empty reports and empty error}">
        <div class="alert alert-info shadow-sm">Chưa có dữ liệu báo cáo.</div>
    </c:if>
</div>
</body>
</html>
