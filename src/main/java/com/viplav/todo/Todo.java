package com.viplav.todo;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Todo extends PanacheEntity {

    @Column(nullable = false)
    public String title;

    public String description;

    @Column(nullable = false)
    public boolean completed = false;
}
