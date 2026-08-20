package com.aryan.ecommarsebackend.dto;

import jakarta.validation.constraints.NotBlank;
import org.antlr.v4.runtime.misc.NotNull;

//here this mean we will take this info from user as request in body :
public class CategoryRequestDTO {
    //here add the fields that you want to take as request when adding category:
    @NotBlank(message = "name field cannot be blank!")
    private String name;
    @NotBlank(message = "description field cannot be blank!")
    private String description;

    //create getter and setter for this:

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
