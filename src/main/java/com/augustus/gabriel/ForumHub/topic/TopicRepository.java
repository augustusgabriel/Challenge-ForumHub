package com.augustus.gabriel.ForumHub.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Long>{
    
    @Query("""
        SELECT t
        FROM Topic t
        JOIN t.author
        JOIN t.category
        ORDER BY t.createdAt ASC
    """)
    Page<Topic> findAllWithAuthorAndCategoryOrdered(Pageable pageable);

    boolean existsByTitleIgnoreCaseAndContentIgnoreCase(String title, String content);
}
