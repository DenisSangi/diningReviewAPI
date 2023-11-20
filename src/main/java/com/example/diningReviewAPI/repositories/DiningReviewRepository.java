package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.DiningReview;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface DiningReviewRepository extends CrudRepository<DiningReview, Integer> {

    Optional<DiningReview> findByUserName(String userName);
    List<DiningReview> findByStatusIsSubmitted();
    List<DiningReview> findByStatusIsPending();
    List<DiningReview> findByStatusIsAccepted();
    List<DiningReview> findByStatusIsRejected();

    Optional<DiningReview> findByIdAndStatusIsSubmitted(Long id);
    Optional<DiningReview> findByIdAndStatusIsPending(Long id);
    Optional<DiningReview> findByIdAndStatusIsAccepted(Long id);
    Optional<DiningReview> findByIdAndStatusIsRejected(Long id);

    List<DiningReview> findByRestaurantId(Long restaurantId);
}
