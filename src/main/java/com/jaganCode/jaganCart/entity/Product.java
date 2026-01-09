package com.jaganCode.jaganCart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Name Field is Required")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "Price Field is Required")
    @PositiveOrZero(message = "Value must be positive or zero")
    private Double price;

    @NotBlank(message = "Description Field is Required")
    private String description;

    private String category;

    private Double ratings = 0.0; //default value is 0.0

    @NotBlank(message = "Seller Field is Required")
    private String seller;

    @NotNull(message =  "Stock Field is Required")
    private Integer stock;

    private Integer numOfReviews = 0; // default value is 0

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    //orphanRemoval is for if i delete child row from parent table it should be deleted from db also
    //cascade all is for if i save parent entity child entity should be saved automatically
    @JoinColumn(name = "product_id") // foreign key column in ProductImage table
    private List<ProductImage> images;

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "product_id") // foreign key column in ProductReview table
    //orphanRemoval is for if i delete child row from parent table it should be deleted from db also
    //cascade all is for if i save parent entity child entity should be saved automatically
    private List<ProductReview> reviews;

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRatings() {
        return ratings;
    }

    public void setRatings(Double ratings) {
        this.ratings = ratings;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getNumOfReviews() {
        return numOfReviews;
    }

    public void setNumOfReviews(Integer numOfReviews) {
        this.numOfReviews = numOfReviews;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Product(Long id, String name, Double price, String description, Double ratings, String seller, Integer stock, Integer numOfReviews , String category ,List<String> images) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.ratings = ratings;
        this.seller = seller;
        this.stock = stock;
        this.numOfReviews = numOfReviews;
        this.category = category;
        this.images = images.stream().map( url -> new ProductImage(url,this)).collect(Collectors.toList());
    }
}
