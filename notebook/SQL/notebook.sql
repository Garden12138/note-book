use notebook;

-- 创建测试数据表
DROP TABLE IF EXISTS tb_test;
CREATE TABLE tb_test(
    f_id VARCHAR(32) PRIMARY KEY,
    f_name VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;

-- 创建用户信息表
DROP TABLE IF EXISTS tb_user;
CREATE TABLE tb_user(
	f_user_id VARCHAR(32) PRIMARY KEY,
 	f_user_name VARCHAR(255),
	f_password VARCHAR(255),
	f_auth_id VARCHAR(32)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;

-- 创建权限信息表
DROP TABLE IF EXISTS tb_auth;
CREATE TABLE tb_auth(
	f_auth_id VARCHAR(32) PRIMARY KEY, 	
	f_token VARCHAR(255),
    f_create_time VARCHAR(255),
	f_user_id VARCHAR(32),
    CONSTRAINT fk_auth_user FOREIGN KEY(f_user_id) REFERENCES tb_user(f_user_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;

-- 创建笔记表
DROP TABLE IF EXISTS tb_note;
CREATE TABLE tb_note(
	f_note_id VARCHAR(32) PRIMARY KEY,
    f_note_title VARCHAR(255),
 	f_note_content VARCHAR(255),
    f_note_create_time DATETIME,
    f_is_draft INT(1),
	f_user_id VARCHAR(32),
    CONSTRAINT fk_note_user FOREIGN KEY(f_user_id) REFERENCES tb_user(f_user_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;