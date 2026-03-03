ALTER TABLE tb_replies
DROP FOREIGN KEY fk_reply_thread;

ALTER TABLE tb_replies
CHANGE COLUMN thread_id topic_id BIGINT NOT NULL;

ALTER TABLE tb_replies
ADD CONSTRAINT fk_reply_topic
FOREIGN KEY (topic_id) REFERENCES tb_topics(id);