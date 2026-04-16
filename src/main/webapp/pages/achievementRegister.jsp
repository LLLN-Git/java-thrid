<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>成果登记</title>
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
        input[type="text"], input[type="date"], select {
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
    <h2>成果登记</h2>
    <form action="achievementRegister" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="projectId">项目ID</label>
            <input type="text" id="projectId" name="projectId" required>
        </div>
        <div class="form-group">
            <label for="achievementType">成果类型</label>
            <select id="achievementType" name="achievementType" required>
                <option value="">请选择</option>
                <option value="论文">论文</option>
                <option value="专利">专利</option>
                <option value="软著">软著</option>
                <option value="其他">其他</option>
            </select>
        </div>
        <div class="form-group">
            <label for="achievementName">成果名称</label>
            <input type="text" id="achievementName" name="achievementName" required>
        </div>
        <div class="form-group">
            <label for="achievementNo">成果编号</label>
            <input type="text" id="achievementNo" name="achievementNo">
        </div>
        <div class="form-group">
            <label for="publishTime">发表/授权时间</label>
            <input type="date" id="publishTime" name="publishTime" required>
        </div>
        <div class="form-group">
            <label for="proof">证明材料</label>
            <input type="file" id="proof" name="proof" required>
        </div>
        <button type="submit">提交</button>
    </form>
</body>
</html>
