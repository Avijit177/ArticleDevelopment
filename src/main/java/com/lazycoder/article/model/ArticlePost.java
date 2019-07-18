package com.lazycoder.article.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "post")
public class ArticlePost {
    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private String description;
    private String imageUrl;
    private String newsReferenceUrl;
    //For Web Post Uri (Non Api)
    private String sharableUrl;
    // Author Id FK or Creator ID or Created By
    @JoinColumn(name = "author_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User author;
    //Topic ID Fk
    @ManyToMany
    private List<Topic> topics;
    private long  publishDateTime;
    private int status;
    private long createDateTime;
    private long updatedDateTime;
    //If updated by editor , Editor id
   @JoinColumn(name = "editor_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User editor;
    //Verified By Reviewer ID FK
    @JoinColumn(name = "verifier_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User verifier;


}
