-- 创建数据库
CREATE DATABASE IF NOT EXISTS innovation_project CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE innovation_project;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    name VARCHAR(50) NOT NULL,
    college VARCHAR(100),
    phone VARCHAR(20)
);

-- 项目表
CREATE TABLE IF NOT EXISTS project (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_no VARCHAR(50) NOT NULL UNIQUE,
    project_name VARCHAR(255) NOT NULL,
    project_type VARCHAR(100),
    leader_id INT NOT NULL,
    tutor_id INT,
    status VARCHAR(50) NOT NULL,
    proposal_path VARCHAR(255),
    total_budget DECIMAL(10,2) NOT NULL,
    create_time DATETIME NOT NULL,
    audit_time DATETIME,
    audit_opinion TEXT,
    FOREIGN KEY (leader_id) REFERENCES user(id),
    FOREIGN KEY (tutor_id) REFERENCES user(id)
);

-- 项目团队表
CREATE TABLE IF NOT EXISTS project_team (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    student_id INT NOT NULL,
    team_role VARCHAR(100),
    FOREIGN KEY (project_id) REFERENCES project(id),
    FOREIGN KEY (student_id) REFERENCES user(id)
);

-- 中期检查表
CREATE TABLE IF NOT EXISTS midterm_check (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    midterm_report_path VARCHAR(255),
    fund_usage TEXT,
    stage_achievement_desc TEXT,
    submit_time DATETIME,
    audit_status VARCHAR(50),
    audit_opinion TEXT,
    audit_time DATETIME,
    FOREIGN KEY (project_id) REFERENCES project(id)
);

-- 结题验收表
CREATE TABLE IF NOT EXISTS conclusion_check (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    conclusion_report_path VARCHAR(255),
    fund_final_path VARCHAR(255),
    achievement_list TEXT,
    submit_time DATETIME,
    audit_status VARCHAR(50),
    audit_opinion TEXT,
    audit_time DATETIME,
    FOREIGN KEY (project_id) REFERENCES project(id)
);

-- 成果表
CREATE TABLE IF NOT EXISTS achievement (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    achievement_type VARCHAR(100) NOT NULL,
    achievement_name VARCHAR(255) NOT NULL,
    achievement_no VARCHAR(100),
    publish_time DATE,
    proof_path VARCHAR(255),
    register_user INT NOT NULL,
    register_time DATETIME NOT NULL,
    audit_status VARCHAR(50),
    FOREIGN KEY (project_id) REFERENCES project(id),
    FOREIGN KEY (register_user) REFERENCES user(id)
);

-- 导师申请表
CREATE TABLE IF NOT EXISTS tutor_apply (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    project_id INT NOT NULL,
    tutor_id INT NOT NULL,
    apply_reason TEXT,
    apply_time DATETIME NOT NULL,
    audit_status VARCHAR(50),
    audit_opinion TEXT,
    audit_time DATETIME,
    FOREIGN KEY (student_id) REFERENCES user(id),
    FOREIGN KEY (project_id) REFERENCES project(id),
    FOREIGN KEY (tutor_id) REFERENCES user(id)
);

-- 经费明细表
CREATE TABLE IF NOT EXISTS fund_detail (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    use_date DATE NOT NULL,
    fund_purpose VARCHAR(255) NOT NULL,
    use_amount DECIMAL(10,2) NOT NULL,
    voucher_path VARCHAR(255),
    register_user INT NOT NULL,
    register_time DATETIME NOT NULL,
    audit_status VARCHAR(50),
    FOREIGN KEY (project_id) REFERENCES project(id),
    FOREIGN KEY (register_user) REFERENCES user(id)
);

-- 消息表
CREATE TABLE IF NOT EXISTS message (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receive_user_id INT NOT NULL,
    message_title VARCHAR(255) NOT NULL,
    message_content TEXT NOT NULL,
    project_id INT,
    send_time DATETIME NOT NULL,
    is_read INT DEFAULT 0,
    FOREIGN KEY (receive_user_id) REFERENCES user(id),
    FOREIGN KEY (project_id) REFERENCES project(id)
);

-- 项目状态变更日志表
CREATE TABLE IF NOT EXISTS project_status_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    old_status VARCHAR(50) NOT NULL,
    new_status VARCHAR(50) NOT NULL,
    change_time DATETIME NOT NULL,
    operator INT NOT NULL,
    FOREIGN KEY (project_id) REFERENCES project(id),
    FOREIGN KEY (operator) REFERENCES user(id)
);

-- 插入默认测试账号
-- 管理员账号：admin / 123456
-- 导师账号：tutor / 123456
-- 学生账号：student / 123456
INSERT IGNORE INTO user (id, username, password, role, name, college, phone) VALUES
(1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员', '管理员', '信息学院', '13800138000'),
(2, 'tutor', 'e10adc3949ba59abbe56e057f20f883e', '导师', '张导师', '信息学院', '13900139000'),
(3, 'student', 'e10adc3949ba59abbe56e057f20f883e', '学生', '李学生', '信息学院', '13700137000'),
(4, 'tutor02', 'e10adc3949ba59abbe56e057f20f883e', '导师', '王老师', '智能制造学院', '13900139001'),
(5, 'student02', 'e10adc3949ba59abbe56e057f20f883e', '学生', '赵一鸣', '信息学院', '13700137001'),
(6, 'student03', 'e10adc3949ba59abbe56e057f20f883e', '学生', '钱雨桐', '经济管理学院', '13700137002'),
(7, 'student04', 'e10adc3949ba59abbe56e057f20f883e', '学生', '孙启明', '自动化学院', '13700137003'),
(8, 'student05', 'e10adc3949ba59abbe56e057f20f883e', '学生', '周佳宁', '计算机学院', '13700137004'),
(9, 'tutor03', 'e10adc3949ba59abbe56e057f20f883e', '导师', '李建华', '计算机学院', '13900139002'),
(10, 'student06', 'e10adc3949ba59abbe56e057f20f883e', '学生', '吴思远', '文学院', '13700137005');

INSERT IGNORE INTO project (id, project_no, project_name, project_type, leader_id, tutor_id, status, proposal_path, total_budget, create_time, audit_time, audit_opinion) VALUES
(1, 'PROJECT_2026041401', '校园智能垃圾分类助手', '创新创业项目', 5, 2, '待审核', NULL, 5000.00, '2026-04-10 09:00:00', NULL, NULL),
(2, 'PROJECT_2026041402', '基于AI的学习提醒小程序', '创新创业项目', 6, 4, '立项通过', NULL, 8000.00, '2026-04-09 10:00:00', '2026-04-11 15:00:00', '同意立项'),
(3, 'PROJECT_2026041403', '校园服务预约系统', '创业实践项目', 7, 9, '中期通过', NULL, 12000.00, '2026-04-08 14:00:00', '2026-04-12 16:00:00', '中期检查通过'),
(4, 'PROJECT_2026041404', '智能问答知识库', '科研训练项目', 8, 2, '结题通过', NULL, 15000.00, '2026-04-07 11:00:00', '2026-04-13 09:30:00', '结题通过');

INSERT IGNORE INTO tutor_apply (id, student_id, project_id, tutor_id, apply_reason, apply_time, audit_status, audit_opinion, audit_time) VALUES
(1, 5, 1, 2, '希望导师指导垃圾分类识别模型设计。', '2026-04-10 10:20:00', '待审核', NULL, NULL),
(2, 6, 2, 4, '希望在AI学习提醒方面获得指导。', '2026-04-09 11:30:00', '通过', '同意指导', '2026-04-11 08:20:00');

INSERT IGNORE INTO message (id, receive_user_id, message_title, message_content, project_id, send_time, is_read) VALUES
(1, 5, '立项审核提醒', '你的项目《校园智能垃圾分类助手》已进入审核阶段，请准备答辩材料。', 1, '2026-04-10 12:00:00', 0),
(2, 6, '中期检查通知', '请在本周内提交《校园服务预约系统》的中期检查材料。', 3, '2026-04-12 09:00:00', 0),
(3, 2, '导师申请提醒', '学生赵一鸣申请你指导《校园智能垃圾分类助手》，请及时处理。', 1, '2026-04-10 12:30:00', 1),
(4, 8, '成果登记提示', '《智能问答知识库》已通过结题，请及时登记论文和证书。', 4, '2026-04-13 10:10:00', 0),
(5, 1, '系统公告', '演示环境已准备完成，欢迎检查用户管理、阶段配置和系统设置页面。', NULL, '2026-04-14 09:00:00', 0),
(6, 7, '项目进度提醒', '你的项目《校园服务预约系统》需要补充阶段成果说明。', 3, '2026-04-14 09:30:00', 0);
