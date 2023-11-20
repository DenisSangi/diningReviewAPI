package com.example.diningReviewAPI.model;

import lombok.Data;

import javax.persistence.*;


@Entity
@Data
@Table(name="DINING_REVIEW")
public class DiningReview {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="USER_ID", unique = true)
    @JoinColumn(name="USER", referencedColumnName="ID")
    private Long userId;

    @Column(name="RESTAURANT_ID", unique=true)
    @JoinColumn(name="RESTAURANT", referencedColumnName="ID")
    private Long restaurantId;

    @Column(name="PEANUT_SCORE")
    private Integer peanutScore;

    @Column(name="EGG_SCORE")
    private Integer eggScore;

    @Column(name ="DAIRY_SCORE")
    private Integer dairyScore;

    @Column(name ="COMMENTARY")
    private String commentary;

    private enum Status {
        SUBMITTED, PENDING, ACCEPTED, REJECTED
    }

}
