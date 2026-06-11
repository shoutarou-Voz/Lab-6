<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kết quả</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="assets/css/style/style.css">
</head>
<body>
<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <div class="text-uppercase small text-muted">Kết quả truy vấn</div>
            <h2 class="fw-bold mb-0">${title}</h2>
        </div>
        <a href="index.jsp" class="btn btn-outline-secondary">← Trang chủ</a>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-danger shadow-sm">${error}</div>
    </c:if>

    <c:if test="${not empty videos}">
        <div class="card app-card">
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Title</th>
                                <th>Views</th>
                                <th>Active</th>
                                <th>Poster</th>
                            </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="v" items="${videos}">
                            <tr>
                                <td class="fw-semibold">${v.id}</td>
                                <td>
                                    <div class="fw-semibold">${v.title}</div>
                                    <div class="text-muted small">${v.description}</div>
                                </td>
                                <td>${v.views}</td>
                                <td>
                                    <span class="badge ${v.active ? 'text-bg-success' : 'text-bg-secondary'}">
                                        ${v.active ? 'Đang bật' : 'Tạm ẩn'}
                                    </span>
                                </td>
                                <td>
                                    <span class="text-muted small">${v.poster}</span>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </c:if>

    <c:if test="${not empty users}">
        <div class="card app-card">
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead>
                            <tr>
                                <th>User ID</th>
                                <th>Họ tên</th>
                                <th>Email</th>
                                <th>Vai trò</th>
                            </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="u" items="${users}">
                            <tr>
                                <td class="fw-semibold">${u.id}</td>
                                <td>${u.fullname}</td>
                                <td>${u.email}</td>
                                <td>
                                    <span class="badge ${u.admin ? 'text-bg-dark' : 'text-bg-primary'}">
                                        ${u.admin ? 'Admin' : 'User'}
                                    </span>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </c:if>

    <c:if test="${empty videos and empty users and empty error}">
        <div class="alert alert-warning shadow-sm">Không có dữ liệu hiển thị.</div>
    </c:if>
</div>
</body>
</html>
