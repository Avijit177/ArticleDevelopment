package com.lazycoder.article.model;

import javax.persistence.*;

@Entity
public class Subscription {
    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @JoinColumn(name = "topic_id", unique = true)
    @OneToOne(cascade = CascadeType.ALL)
    private Topic topic;

   @JoinColumn(name = "user_id", unique = true, insertable = false, updatable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private User user;

    private boolean status;

    private long subscriptionDate;

    private long unsubscriptionDate;
}
