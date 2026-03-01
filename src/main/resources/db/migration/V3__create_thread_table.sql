CREATE TABLE tb_topics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(50),
    content TEXT,
    status VARCHAR(30) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    CONSTRAINT fk_thread_user FOREIGN KEY (user_id) REFERENCES tb_users(id),
    CONSTRAINT fk_thread_category FOREIGN KEY (category_id) REFERENCES tb_categories(id)
);