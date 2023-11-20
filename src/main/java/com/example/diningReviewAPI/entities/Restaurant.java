package com.example.diningReviewAPI.entities;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name="RESTAURANT")
public class Restaurant {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="NAME", unique=true)
    private String name;

    @Column(name="ZIP_CODE", unique=true)
    private String zipCode;

    @Column(name="ALLERGY_PEANUT_SCORE")
    private Float allergyPeanutScore;

    @Column(name="ALLERGY_EGG_SCORE")
    private Float allergyEggScore;

    @Column(name="ALLERGY_DAIRY_SCORE")
    private Float allergyDairyScore;

    @Column(name="OVERALL_SCORE")
    private Float overallScore;

}
