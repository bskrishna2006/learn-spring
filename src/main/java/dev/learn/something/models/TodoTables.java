package dev.learn.something.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class TodoTables {
    @Id
    @GeneratedValue
    long todoId;
    String name;
    String description;
    boolean isCompleted;
}
