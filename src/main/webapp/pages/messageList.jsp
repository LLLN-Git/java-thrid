<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>消息列表</title>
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
        .unread {
            font-weight: bold;
            background-color: #e3f2fd;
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
    <h2>消息列表</h2>
    <table>
        <thead>
            <tr>
                <th>标题</th>
                <th>内容</th>
                <th>关联项目</th>
                <th>发送时间</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${messages}" var="message">
                <tr class="${message.isRead == 0 ? 'unread' : ''}">
                    <td>${message.messageTitle}</td>
                    <td>${message.messageContent}</td>
                    <td>${message.projectId}</td>
                    <td>${message.sendTime}</td>
                    <td>${message.isRead == 0 ? '未读' : '已读'}</td>
                    <td>
                        <div class="actions">
                            <a href="messageRead?messageId=${message.id}" class="btn-primary">标记已读</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
