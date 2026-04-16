<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>经费明细列表</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
        }
        .budget-info {
            background-color: #f5f5f5;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
        }
        .budget-info p {
            margin: 5px 0;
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
    <h2>经费明细列表</h2>
    <div class="budget-info">
        <p><strong>总预算：</strong>${totalBudget} 元</p>
        <p><strong>已使用：</strong>${totalUsage} 元</p>
        <p><strong>剩余：</strong>${remainingBudget} 元</p>
    </div>
    <table>
        <thead>
            <tr>
                <th>使用日期</th>
                <th>经费用途</th>
                <th>使用金额</th>
                <th>凭证材料</th>
                <th>登记人</th>
                <th>登记时间</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${fundDetails}" var="fundDetail">
                <tr>
                    <td>${fundDetail.useDate}</td>
                    <td>${fundDetail.fundPurpose}</td>
                    <td>${fundDetail.useAmount}</td>
                    <td><a href="${fundDetail.voucherPath}" target="_blank">查看</a></td>
                    <td>${fundDetail.registerUser}</td>
                    <td>${fundDetail.registerTime}</td>
                    <td>${fundDetail.auditStatus}</td>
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
