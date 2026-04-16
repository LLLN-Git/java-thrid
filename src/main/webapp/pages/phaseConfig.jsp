<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>阶段配置</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        h2 { margin-bottom: 12px; color: #333; }
        .summary { color: #666; margin-bottom: 18px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; vertical-align: top; }
        th { background: #f2f2f2; }
        tr:hover { background: #f8f8f8; }
        .count { font-weight: bold; color: #1565c0; }
    </style>
</head>
<body>
    <h2>阶段配置</h2>
    <div class="summary">当前共有 ${projectTotal} 个项目，下面是演示用的阶段配置视图。</div>
    <table>
        <thead>
            <tr>
                <th>阶段名称</th>
                <th>配置说明</th>
                <th>关联项目数</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${phaseConfigs}" var="phase">
                <tr>
                    <td>${phase.name}</td>
                    <td>${phase.description}</td>
                    <td class="count">${phase.projectCount}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>