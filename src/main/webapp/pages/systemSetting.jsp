<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>系统设置</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        h2 { margin-bottom: 12px; color: #333; }
        .summary { color: #666; margin-bottom: 18px; }
        .stats { display: grid; grid-template-columns: repeat(auto-fit, minmax(180px, 1fr)); gap: 12px; margin-bottom: 20px; }
        .card { background: #f7f9fc; border: 1px solid #e5eaf2; border-radius: 8px; padding: 16px; }
        .card .label { color: #666; font-size: 13px; margin-bottom: 8px; }
        .card .value { color: #222; font-size: 24px; font-weight: bold; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #f2f2f2; }
    </style>
</head>
<body>
    <h2>系统设置</h2>
    <div class="summary">这里展示的是演示环境的核心参数和统计信息，方便老师快速了解系统当前状态。</div>

    <div class="stats">
        <div class="card"><div class="label">用户总数</div><div class="value">${userCount}</div></div>
        <div class="card"><div class="label">项目总数</div><div class="value">${projectCount}</div></div>
        <div class="card"><div class="label">导师数</div><div class="value">${tutorCount}</div></div>
        <div class="card"><div class="label">学生数</div><div class="value">${studentCount}</div></div>
    </div>

    <table>
        <thead>
            <tr>
                <th>设置项</th>
                <th>当前值</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${settings}" var="setting">
                <tr>
                    <td>${setting.key}</td>
                    <td>${setting.value}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>