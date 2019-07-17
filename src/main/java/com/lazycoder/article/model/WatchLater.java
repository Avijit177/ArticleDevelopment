package com.lazycoder.article.model;

import javax.persistence.*;

@Entity
public class WatchLater {
    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @JoinColumn(name = "post_id", unique = true)
    @OneToOne(cascade = CascadeType.ALL)
    private ArticlePost post;

   @JoinColumn(name = "user_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User user;

    private boolean status;

    private long createdDateTime;

    private long removeDateTime;
}
