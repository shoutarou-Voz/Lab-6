<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>PolyOE - Giải trí trực tuyến</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="assets/css/style/style.css">
</head>
<body>
<div class="hero-banner">
    <div class="container py-5">
        <div class="text-center text-white">
            <div class="badge rounded-pill text-bg-light text-primary px-3 py-2 mb-3">Lab 06 • JPA • SQL Server</div>
            <h1 class="display-5 fw-bold mb-3">PolyOE</h1>
            <p class="lead mb-0">Quản lý video yêu thích, truy vấn JPQL, NamedQuery, Native SQL và Stored Procedure</p>
        </div>
    </div>
</div>

<div class="container py-5">
    <div class="row g-4">
        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Video yêu thích theo User</h5>
                    <form action="find-by-user" method="post">
                        <input type="text" name="userId" class="form-control mb-3" placeholder="Nhập User ID" required>
                        <button type="submit" class="btn btn-primary w-100">Tìm kiếm</button>
                    </form>
                    <small class="text-muted d-block mt-2">Bài 2 • Quan hệ Favorite → Video</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Video theo từ khóa title</h5>
                    <form action="find-by-keyword" method="post">
                        <input type="text" name="keyword" class="form-control mb-3" placeholder="Từ khóa" required>
                        <button type="submit" class="btn btn-primary w-100">Tìm kiếm</button>
                    </form>
                    <small class="text-muted d-block mt-2">Bài 2 • LIKE trong JPQL</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Người dùng thích video</h5>
                    <form action="find-users-by-video" method="post">
                        <input type="text" name="videoId" class="form-control mb-3" placeholder="Nhập Video ID" required>
                        <button type="submit" class="btn btn-primary w-100">Tìm kiếm</button>
                    </form>
                    <small class="text-muted d-block mt-2">Bài 2 • Ngược lại của quan hệ</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Video có / không yêu thích</h5>
                    <div class="d-grid gap-2">
                        <a href="show-by-favorite?type=has" class="btn btn-success">Có yêu thích</a>
                        <a href="show-by-favorite?type=not" class="btn btn-outline-secondary">Không yêu thích</a>
                    </div>
                    <small class="text-muted d-block mt-2">Bài 2 • IS EMPTY / IS NOT EMPTY</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Báo cáo lượt thích</h5>
                    <a href="report-by-video" class="btn btn-info w-100 text-white">Xem báo cáo</a>
                    <small class="text-muted d-block mt-2">Bài 2 • Constructor expression</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">10 video ngẫu nhiên</h5>
                    <a href="random10" class="btn btn-warning w-100">Lấy ngẫu nhiên</a>
                    <small class="text-muted d-block mt-2">Bài 4 • Native SQL</small>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-4">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Stored Procedure theo năm</h5>
                    <form action="sp-favorite-by-year" method="post">
                        <input type="number" name="year" class="form-control mb-3" placeholder="Ví dụ: 2023" required>
                        <button type="submit" class="btn btn-dark w-100">Thống kê</button>
                    </form>
                    <small class="text-muted d-block mt-2">Bài 4 • spFavoriteByYear</small>
                </div>
            </div>
        </div>

        <div class="col-md-12">
            <div class="card app-card h-100">
                <div class="card-body">
                    <h5 class="card-title mb-3">Truy vấn nâng cao với @NamedQuery</h5>
                    <form action="named-query-demo" method="post" class="row g-3 align-items-end">
                        <div class="col-md-3">
                            <label class="form-label">Kiểu truy vấn</label>
                            <select name="action" id="actionSelect" class="form-select" required>
                                <option value="keyword">Theo từ khóa</option>
                                <option value="user">Theo User ID</option>
                                <option value="range">Theo khoảng ngày</option>
                                <option value="months">Theo danh sách tháng</option>
                            </select>
                        </div>
                        <div class="col-md-6" id="dynamicInput">
                            <label class="form-label">Giá trị</label>
                            <input type="text" name="keyword" class="form-control" placeholder="Nhập từ khóa">
                        </div>
                        <div class="col-md-3">
                            <button type="submit" class="btn btn-primary w-100">Thực hiện</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
const actionSelect = document.getElementById('actionSelect');
const dynamicInput = document.getElementById('dynamicInput');

function renderDynamicInput(value) {
    if (value === 'keyword') {
        dynamicInput.innerHTML = '<label class="form-label">Giá trị</label><input type="text" name="keyword" class="form-control" placeholder="Nhập từ khóa">';
    } else if (value === 'user') {
        dynamicInput.innerHTML = '<label class="form-label">User ID</label><input type="text" name="userId" class="form-control" placeholder="Nhập User ID">';
    } else if (value === 'range') {
        dynamicInput.innerHTML = '<label class="form-label">Khoảng ngày</label><div class="row g-2"><div class="col"><input type="date" name="minDate" class="form-control"></div><div class="col"><input type="date" name="maxDate" class="form-control"></div></div>';
    } else if (value === 'months') {
        dynamicInput.innerHTML = '<label class="form-label">Chọn tháng</label><select name="months" class="form-select" multiple size="6"><option value="1">Tháng 1</option><option value="2">Tháng 2</option><option value="3">Tháng 3</option><option value="4">Tháng 4</option><option value="5">Tháng 5</option><option value="6">Tháng 6</option><option value="7">Tháng 7</option><option value="8">Tháng 8</option><option value="9">Tháng 9</option><option value="10">Tháng 10</option><option value="11">Tháng 11</option><option value="12">Tháng 12</option></select><small class="text-muted">Giữ Ctrl để chọn nhiều tháng</small>';
    }
}
actionSelect.addEventListener('change', () => renderDynamicInput(actionSelect.value));
renderDynamicInput(actionSelect.value);
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
