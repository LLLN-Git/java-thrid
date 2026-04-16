<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>结题验收审核</title>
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
        textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            height: 100px;
        }
        .radio-group {
            display: flex;
            gap: 20px;
            margin-bottom: 20px;
        }
        .radio-group label {
            display: flex;
            align-items: center;
            gap: 5px;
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
    <h2>结题验收审核</h2>
    <form action="conclusionAudit" method="post">
        <input type="hidden" name="projectId" value="${param.projectId}">
        <div class="form-group">
            <label>审核结果</label>
            <div class="radio-group">
                <label><input type="radio" name="status" value="通过" required> 通过</label>
                <label><input type="radio" name="status" value="未通过"> 未通过</label>
            </div>
        </div>
        <div class="form-group">
            <label for="auditOpinion">审核意见</label>
            <textarea id="auditOpinion" name="auditOpinion" required></textarea>
        </div>
        <button type="submit">提交审核</button>
    </form>
</body>
</html>
