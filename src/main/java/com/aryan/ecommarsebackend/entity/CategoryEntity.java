package com.aryan.ecommarsebackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "categoryEntity")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //create category entity:
    private Integer id;
    @NotBlank(message = "name field cannot be blank!")
    private String name;
    @NotBlank(message = "their must have to some description!")
    private String description;


    //create constructor to assign he values:
    public CategoryEntity(String name,String description)
    {
        this.name=name;
        this.description=description;
    }

    public CategoryEntity()
    {

    }
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
