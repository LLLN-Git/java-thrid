<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>成果列表</title>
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
        .status {
            padding: 4px 8px;
            border-radius: 4px;
            font-size: 12px;
        }
        .status-pending {
            background-color: #ffeb3b;
            color: #333;
        }
        .status-approved {
            background-color: #4caf50;
            color: white;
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
        .btn-success {
            background-color: #4caf50;
            color: white;
        }
        .btn-success:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h2>成果列表</h2>
    <table>
        <thead>
            <tr>
                <th>成果类型</th>
                <th>成果名称</th>
                <th>成果编号</th>
                <th>发表/授权时间</th>
                <th>证明材料</th>
                <th>登记人</th>
                <th>登记时间</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${achievements}" var="achievement">
                <tr>
                    <td>${achievement.achievementType}</td>
                    <td>${achievement.achievementName}</td>
                    <td>${achievement.achievementNo}</td>
                    <td>${achievement.publishTime}</td>
                    <td><a href="${achievement.proofPath}" target="_blank">查看</a></td>
                    <td>${achievement.registerUser}</td>
                    <td>${achievement.registerTime}</td>
                    <td>
                        <span class="status 
                            <c:if test='${achievement.auditStatus.equals("待审核")}'>status-pending</c:if>
                            <c:if test='${achievement.auditStatus.equals("通过")}'>status-approved</c:if>
                        ">
                            ${achievement.auditStatus}
                        </span>
                    </td>
                    <td>
                        <div class="actions">
                            <a href="#" class="btn-primary">查看</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
