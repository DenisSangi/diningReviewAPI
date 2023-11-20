package com.example.diningReviewAPI.entities;

import com.example.diningReviewAPI.enums.StatusType;
import lombok.Data;

import javax.persistence.*;


@Entity
@Data
@Table(name="DINING_REVIEW")
public class DiningReview {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="USER_NAME", unique = true)
    @JoinColumn(name="USER", referencedColumnName="NAME")
    private Long userName;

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

    @Column(name="STATUS")
    @Enumerated(EnumType.STRING)
    private StatusType status;

}
