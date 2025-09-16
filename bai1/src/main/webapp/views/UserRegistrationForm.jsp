<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Đăng ký người dùng</title>
    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">

<div class="card shadow-lg" style="width: 420px;">
    <div class="card-body">
        <h3 class="card-title text-center mb-4">Form Đăng Ký</h3>

        <!-- Hiển thị lỗi -->
        <c:if test="${not empty errors}">
            <div class="alert alert-danger">
                <ul class="mb-0">
                    <c:forEach var="err" items="${errors}">
                        <li>${err}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>

        <form action="user?action=register" method="post">
            <div class="mb-3">
                <label class="form-label">Họ</label>
                <input type="text" class="form-control" name="lastName" value="${userData.lastName}">
            </div>

            <div class="mb-3">
                <label class="form-label">Tên</label>
                <input type="text" class="form-control" name="firstName" value="${userData.firstName}">
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" class="form-control" name="email" value="${userData.email}">
            </div>

            <div class="mb-3">
                <label class="form-label">Mật khẩu</label>
                <input type="password" class="form-control" name="password">
            </div>

            <div class="mb-3">
                <label class="form-label">Ngày sinh</label>
                <div class="d-flex gap-2">
                    <select name="day" class="form-select">
                        <option value="">Ngày</option>
                        <c:forEach begin="1" end="31" var="i">
                            <option value="${i}" ${userData.birthday.dayOfMonth == i ? 'selected' : ''}>${i}</option>
                        </c:forEach>
                    </select>

                    <select name="month" class="form-select">
                        <option value="">Tháng</option>
                        <c:forEach begin="1" end="12" var="i">
                            <option value="${i}" ${userData.birthday.monthValue == i ? 'selected' : ''}>${i}</option>
                        </c:forEach>
                    </select>

                    <select name="year" class="form-select">
                        <option value="">Năm</option>
                        <c:forEach begin="1900" end="2024" var="i">
                            <option value="${i}" ${userData.birthday.year == i ? 'selected' : ''}>${i}</option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Giới tính</label>
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="Male"
                    ${userData.gender == 'Male' ? 'checked' : ''}>
                    <label class="form-check-label">Nam</label>
                </div>
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="Female"
                    ${userData.gender == 'Female' ? 'checked' : ''}>
                    <label class="form-check-label">Nữ</label>
                </div>
            </div>

            <button type="submit" class="btn btn-primary w-100">Đăng ký</button>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
