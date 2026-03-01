CREATE TABLE tb_replies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    content TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    author_id BIGINT NOT NULL, 
    thread_id BIGINT NOT NULL,
    CONSTRAINT fk_reply_user FOREIGN KEY (author_id) REFERENCES tb_users(id),
    CONSTRAINT fk_reply_thread FOREIGN KEY (thread_id) REFERENCES tb_topics(id)
);