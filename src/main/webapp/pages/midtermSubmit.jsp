<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>中期材料提交</title>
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
        input[type="text"], textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        textarea {
            height: 100px;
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
    <h2>中期材料提交</h2>
    <form action="midtermSubmit" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="projectId">项目ID</label>
            <input type="text" id="projectId" name="projectId" required>
        </div>
        <div class="form-group">
            <label for="midtermReport">中期进展报告</label>
            <input type="file" id="midtermReport" name="midtermReport" required>
        </div>
        <div class="form-group">
            <label for="fundUsage">经费使用明细</label>
            <textarea id="fundUsage" name="fundUsage" required></textarea>
        </div>
        <div class="form-group">
            <label for="stageAchievementDesc">阶段性成果说明</label>
            <textarea id="stageAchievementDesc" name="stageAchievementDesc" required></textarea>
        </div>
        <button type="submit">提交</button>
    </form>
</body>
</html>
