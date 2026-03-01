package com.augustus.gabriel.ForumHub.topic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Long>{
    
    boolean existsByTitleIgnoreCaseAndContentIgnoreCase(String title, String content);
}
