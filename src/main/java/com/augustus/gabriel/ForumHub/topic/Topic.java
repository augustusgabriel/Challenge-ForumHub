package com.augustus.gabriel.ForumHub.topic;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.augustus.gabriel.ForumHub.category.Category;
import com.augustus.gabriel.ForumHub.reply.Reply;
import com.augustus.gabriel.ForumHub.user.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "tb_topics")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Topic {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private TopicStatus status = TopicStatus.OPEN;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User author;
    
    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Builder.Default
    @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Reply> replies = new HashSet<>();

    @Column(
        name = "created_at",
        nullable = false,
        updatable = false,
        insertable = false
    )
    private LocalDateTime createdAt;

    @Column(
        name = "updated_at",
        nullable = false,
        updatable = false,
        insertable = false
    )
    private LocalDateTime updatedAt;

    public void updateDetails(String newTitle, String newContent, Category newCategory){

        if (this.status == TopicStatus.CLOSED){
            throw new RuntimeException("Cannot update a closed topic.");
        }

        if (newTitle == null || newTitle.isBlank()){
            throw new RuntimeException("Topic title is mandatory.");
        }

        if (newContent == null || newContent.isBlank()){
            throw new RuntimeException("Topic content is mandatory.");
        }

        if (newCategory == null){
            throw new RuntimeException("Topic category is mandatory.");
        }

        this.title = newTitle.trim();
        this.content = newContent.trim();
        this.category = newCategory;
    }
}
