package com.example.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private Status status = Status.TODO;

    @ManyToOne
    private Project project;

    public enum Status {
        TODO, IN_PROGRESS, DONE
    }
}
