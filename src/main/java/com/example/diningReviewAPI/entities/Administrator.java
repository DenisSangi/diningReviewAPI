package com.example.diningReviewAPI.entities;

import lombok.Data;

@Data
public class Administrator {

    private Boolean reviewAcceptedByAdmin;
    private DiningReview diningReview;

}
