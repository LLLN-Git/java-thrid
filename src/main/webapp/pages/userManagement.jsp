<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>用户管理</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        h2 { margin-bottom: 12px; color: #333; }
        .summary { color: #666; margin-bottom: 18px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #f2f2f2; }
        tr:hover { background: #f8f8f8; }
        .role { display: inline-block; padding: 4px 8px; border-radius: 4px; font-size: 12px; }
        .role-student { background: #e3f2fd; color: #0d47a1; }
        .role-tutor { background: #e8f5e9; color: #1b5e20; }
        .role-admin { background: #fff3e0; color: #e65100; }
    </style>
</head>
<body>
    <h2>用户管理</h2>
    <div class="summary">当前共有 ${users.size()} 个用户，用于演示学生、导师、管理员三类账号。</div>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>用户名</th>
                <th>姓名</th>
                <th>角色</th>
                <th>学院</th>
                <th>电话</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${users}" var="user">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.username}</td>
                    <td>${user.name}</td>
                    <td>
                        <c:choose>
                            <c:when test='${user.role eq "学生"}'>
                                <span class="role role-student">${user.role}</span>
                            </c:when>
                            <c:when test='${user.role eq "导师"}'>
                                <span class="role role-tutor">${user.role}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="role role-admin">${user.role}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${user.college}</td>
                    <td>${user.phone}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>