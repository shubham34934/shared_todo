package com.shubhamshudhanshu.todo.entity;

import jakarta.persistence.*;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;

    public enum Status{
        IN_PROGRESS,
        ADDED,
        COMPLETED,
        CANCELLED
    }
    @Enumerated(EnumType.STRING)
    private Status status;

}
