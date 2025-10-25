package com.example.demo.model;
import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String image;
    private String Category ;

    public Category() {}

    public Category(String title, String image, String slug) {
        this.title = title;
        this.image = image;
        this.Category = slug;
    }

    // Getters and Setters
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

    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }

    public String getSlug() {
        return Category;
    }
    public void setSlug(String Category) {
        this.Category = Category;
    }
}
