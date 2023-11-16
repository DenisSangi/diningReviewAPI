package com.example.diningReviewAPI.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name="RESTAURANT")
public @Data class Restaurant {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="RESTAURANT_NAME")
    private String restaurantName;

    @Column(name="RESTAURANT_ADDRESS")
    private String restaurantAddress;

    @Column(name="RESTAURANT_PHONE")
    private String restaurantPhone;

    @Column(name="RESTAURANT_PEANUT_SCORE")
    private Float restaurantPeanutScore;

    @Column(name="RESTAURANT_EGG_SCORE")
    private Float restaurantEggScore;

    @Column(name="RESTAURANT_DAIRY_SCORE")
    private Float restaurantDairyScore;

    @Column(name="RESTAURANT_OVERALL_SCORE")
    private Float restaurantOverallScore;


}
