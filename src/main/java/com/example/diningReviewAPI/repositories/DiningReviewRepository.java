package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.Administrator;
import com.example.diningReviewAPI.entities.DiningReview;
import com.example.diningReviewAPI.enums.Status;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface DiningReviewRepository extends CrudRepository<DiningReview, Integer> {

    //DiningReview submitReview(DiningReview diningReview);
    public List<DiningReview> getByStatusIsPending();
    //DiningReview approveReview();
    //DiningReview rejectReview();
    public List<DiningReview> getByRestaurantIdAndStatusIsAccepted(Long restaurantId, Status status);
}
