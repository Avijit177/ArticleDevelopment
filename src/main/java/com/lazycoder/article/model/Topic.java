package com.lazycoder.article.model;

import javax.persistence.*;
import java.util.List;

@Entity
public class Topic {

    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String topicName;
    private String description;
    private long createDateTime;
    private long updatedDateTime;
    @JoinColumn(name = "user_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User creator;
    @JoinColumn(name = "user_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User editor;

    @ManyToMany(mappedBy = "topics")
    private List<ArticlePost> articlePosts;

}
