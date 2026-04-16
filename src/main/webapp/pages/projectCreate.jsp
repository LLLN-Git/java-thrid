<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>项目创建</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            color: #555;
        }
        input[type="text"], input[type="number"], select, textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        input[type="file"] {
            margin-top: 5px;
        }
        button {
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h2>项目创建</h2>
    <form action="projectCreate" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="projectName">项目名称</label>
            <input type="text" id="projectName" name="projectName" required>
        </div>
        <div class="form-group">
            <label for="projectType">项目类型</label>
            <select id="projectType" name="projectType" required>
                <option value="">请选择</option>
                <option value="科技创新">科技创新</option>
                <option value="创业实践">创业实践</option>
                <option value="社会调研">社会调研</option>
                <option value="其他">其他</option>
            </select>
        </div>
        <div class="form-group">
            <label for="totalBudget">总预算</label>
            <input type="number" id="totalBudget" name="totalBudget" step="0.01" required>
        </div>
        <div class="form-group">
            <label for="proposal">立项申请书</label>
            <input type="file" id="proposal" name="proposal" required>
        </div>
        <button type="submit">提交</button>
    </form>
</body>
</html>
