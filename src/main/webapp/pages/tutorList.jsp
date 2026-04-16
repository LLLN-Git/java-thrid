<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>导师列表</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #f2f2f2;
            font-weight: bold;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .actions {
            display: flex;
            gap: 10px;
        }
        .actions a {
            padding: 6px 12px;
            text-decoration: none;
            border-radius: 4px;
            font-size: 14px;
        }
        .btn-primary {
            background-color: #2196f3;
            color: white;
        }
        .btn-primary:hover {
            background-color: #0b7dda;
        }
    </style>
</head>
<body>
    <h2>导师列表</h2>
    <table>
        <thead>
            <tr>
                <th>姓名</th>
                <th>所属学院</th>
                <th>联系电话</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${tutors}" var="tutor">
                <tr>
                    <td>${tutor.name}</td>
                    <td>${tutor.college}</td>
                    <td>${tutor.phone}</td>
                    <td>
                        <div class="actions">
                            <a href="pages/tutorApply.jsp?tutorId=${tutor.id}" class="btn-primary">申请</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
