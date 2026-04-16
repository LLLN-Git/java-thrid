<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>经费明细添加</title>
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
        input[type="text"], input[type="date"], input[type="number"] {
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
    <h2>经费明细添加</h2>
    <form action="fundDetailAdd" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="projectId">项目ID</label>
            <input type="text" id="projectId" name="projectId" required>
        </div>
        <div class="form-group">
            <label for="useDate">使用日期</label>
            <input type="date" id="useDate" name="useDate" required>
        </div>
        <div class="form-group">
            <label for="fundPurpose">经费用途</label>
            <input type="text" id="fundPurpose" name="fundPurpose" required>
        </div>
        <div class="form-group">
            <label for="useAmount">使用金额</label>
            <input type="number" id="useAmount" name="useAmount" step="0.01" required>
        </div>
        <div class="form-group">
            <label for="voucher">凭证材料</label>
            <input type="file" id="voucher" name="voucher" required>
        </div>
        <button type="submit">提交</button>
    </form>
</body>
</html>
