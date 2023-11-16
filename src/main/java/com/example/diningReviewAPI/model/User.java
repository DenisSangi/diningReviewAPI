package com.example.diningReviewAPI.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name="USER")
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="USER_NAME", unique=true)
    private String userName;

    @Column(name="USER_CITY")
    private String userCity;

    @Column(name="USER_STATE")
    private String userState;

    @Column(name="USER_ZIPCODE")
    private Integer userZipcode;

    @Column(name="HAS_PEANUT_ALLERGIE")
    private Boolean hasPeanutAllergie;

    @Column(name="HAS_EGG_ALLERGIE")
    private Boolean hasEggAllergie;

    @Column(name ="HAS_DAIRY_ALLERGIE")
    private Boolean hasDairyAllergie;

}
