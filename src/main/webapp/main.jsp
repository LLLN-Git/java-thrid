<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>大学生创新创业项目管理系统</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: Arial, sans-serif;
            height: 100vh;
            overflow: hidden;
        }
        .container {
            display: flex;
            flex-direction: column;
            height: 100%;
        }
        .header {
            height: 10%;
            background-color: #333;
            color: white;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 0 20px;
        }
        .header-left {
            font-size: 18px;
            font-weight: bold;
        }
        .header-right {
            display: flex;
            align-items: center;
            gap: 20px;
        }
        .header-right a {
            color: white;
            text-decoration: none;
        }
        .header-right a:hover {
            text-decoration: underline;
        }
        .content {
            display: flex;
            flex: 1;
            overflow: hidden;
        }
        .sidebar {
            width: 30%;
            background-color: #f0f0f0;
            border-right: 1px solid #ddd;
            padding: 20px;
        }
        .sidebar h3 {
            margin-bottom: 20px;
            color: #333;
        }
        .sidebar ul {
            list-style: none;
        }
        .sidebar li {
            margin-bottom: 10px;
        }
        .sidebar a {
            display: block;
            padding: 10px;
            color: #333;
            text-decoration: none;
            border-radius: 4px;
        }
        .sidebar a:hover {
            background-color: #ddd;
        }
        .main-content {
            flex: 1;
            overflow: hidden;
        }
        .main-content iframe {
            width: 100%;
            height: 100%;
            border: none;
        }
        .footer {
            height: 10%;
            background-color: #333;
            color: white;
            display: flex;
            justify-content: center;
            align-items: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <div class="header-left">大学生创新创业项目管理系统</div>
            <div class="header-right">
                <span>欢迎，<%= session.getAttribute("name") %></span>
                <a href="logout">退出登录</a>
            </div>
        </div>
        <div class="content">
            <div class="sidebar">
                <h3>导航菜单</h3>
                <ul>
                    <% String role = (String) session.getAttribute("role"); %>
                    <% if ("学生".equals(role)) { %>
                        <li><a href="projectList" target="mainFrame">我的项目</a></li>
                        <li><a href="pages/projectCreate.jsp" target="mainFrame">立项申请</a></li>
                        <li><a href="pages/midtermSubmit.jsp" target="mainFrame">中期检查</a></li>
                        <li><a href="pages/conclusionSubmit.jsp" target="mainFrame">结题验收</a></li>
                        <li><a href="pages/achievementRegister.jsp" target="mainFrame">成果登记</a></li>
                        <li><a href="tutorList" target="mainFrame">导师选择</a></li>
                        <li><a href="pages/fundDetailAdd.jsp" target="mainFrame">经费明细</a></li>
                    <% } else if ("导师".equals(role)) { %>
                        <li><a href="projectList" target="mainFrame">待审核项目</a></li>
                        <li><a href="projectList" target="mainFrame">我的指导项目</a></li>
                        <li><a href="pages/tutorApplyHandle.jsp" target="mainFrame">学生申请</a></li>
                    <% } else if ("管理员".equals(role)) { %>
                        <li><a href="projectList" target="mainFrame">全量项目管理</a></li>
                        <li><a href="userManagement" target="mainFrame">用户管理</a></li>
                        <li><a href="phaseConfig" target="mainFrame">阶段配置</a></li>
                        <li><a href="systemSetting" target="mainFrame">系统设置</a></li>
                    <% } %>
                    <li><a href="messageList" target="mainFrame">消息通知</a></li>
                </ul>
            </div>
            <div class="main-content">
                <iframe name="mainFrame" src="projectList"></iframe>
            </div>
        </div>
        <div class="footer">
            © 2026 大学生创新创业项目管理系统
        </div>
    </div>
</body>
</html>
