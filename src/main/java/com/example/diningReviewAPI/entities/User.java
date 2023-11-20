package com.example.diningReviewAPI.entities;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name="USER")
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="NAME", unique=true)
    private String name;

    @Column(name="CITY")
    private String city;

    @Column(name="STATE")
    private String state;

    @Column(name="ZIPCODE")
    private Integer zipcode;

    @Column(name="PEANUT_ALLERGY")
    private Boolean hasPeanutAllergy;

    @Column(name="EGG_ALLERGY")
    private Boolean hasEggAllergy;

    @Column(name ="DAIRY_ALLERGY")
    private Boolean hasDairyAllergy;

}
