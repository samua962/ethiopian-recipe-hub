package com.recipehub.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;


@Entity                         // @Entity Tells JPA this class represents a database entity
@Table(name = "recipes")       //    @Table	Defines the database table name
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    //    @GeneratedValue	Generates the ID automatically
    private  Long id;

    @Column(nullable = false, length = 150)             //    @Column	Configures the database column
    private  String title;

    @Column(columnDefinition = "TEXT")
    private String description;

 //    @Column(columnDefinition = "TEXT")
//    private String author;

    private Integer preparationTime;

    private Integer cookingTime;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;


    public Recipe() {
    }

    @PrePersist    //    @PrePersist	Executes before the entity is first saved
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

//    public String getAuthor() {
//        return author;
//    }
//
//    public void setAuthor(String author) {
//        this.author = author;
//    }

    public Integer getPreparationTime() {
        return preparationTime;
    }

    public void setPreparationTime(Integer preparationTime) {
        this.preparationTime = preparationTime;
    }

    public Integer getCookingTime() {
        return cookingTime;
    }

    public void setCookingTime(Integer cookingTime) {
        this.cookingTime = cookingTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}