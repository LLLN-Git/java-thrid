<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>项目列表</title>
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
        .status-rejected {
            background-color: #f44336;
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
        .btn-danger {
            background-color: #f44336;
            color: white;
        }
        .btn-danger:hover {
            background-color: #d32f2f;
        }
    </style>
</head>
<body>
    <h2>项目列表</h2>
    <table>
        <thead>
            <tr>
                <th>项目编号</th>
                <th>项目名称</th>
                <th>项目类型</th>
                <th>负责人</th>
                <th>导师</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${projects}" var="project">
                <tr>
                    <td>${project.projectNo}</td>
                    <td>${project.projectName}</td>
                    <td>${project.projectType}</td>
                    <td>${project.leaderName != null ? project.leaderName : project.leaderId}</td>
                    <td>${project.tutorName != null ? project.tutorName : '未分配'}</td>
                    <td>
                        <span class="status 
                            <c:if test='${project.status.equals("待提交") || project.status.equals("待审核")}'>status-pending</c:if>
                            <c:if test='${project.status.equals("立项通过") || project.status.equals("中期通过") || project.status.equals("结题通过")}'>status-approved</c:if>
                            <c:if test='${project.status.equals("未通过")}'>status-rejected</c:if>
                        ">
                            ${project.status}
                        </span>
                    </td>
                    <td>
                        <div class="actions">
                            <a href="#" class="btn-primary">查看</a>
                            <c:if test='${project.status.equals("待审核")}'>
                                <a href="pages/projectAudit.jsp?projectId=${project.id}" class="btn-success">审核</a>
                            </c:if>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
