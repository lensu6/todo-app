-- Todoテーブルの作成
CREATE TABLE todo (
    todo_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    todo_title VARCHAR(255) NOT NULL,
    todo_description TEXT,
    todo_due_date DATE,
    todo_priority ENUM('HIGH', 'MEDIUM', 'LOW') DEFAULT 'MEDIUM',
    todo_status ENUM('IN_PROGRESS', 'COMPLETED', 'EXPIRED') DEFAULT 'IN_PROGRESS' NOT NULL,
    todo_created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    todo_deleted_date TIMESTAMP NULL DEFAULT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);