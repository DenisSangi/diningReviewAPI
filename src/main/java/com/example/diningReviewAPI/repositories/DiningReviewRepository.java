package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.DiningReview;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.Stack;

public interface DiningReviewRepository extends CrudRepository<DiningReview, Integer> {

    Optional<DiningReview> findByIdAndUserName(Long id, String userName);
    List<DiningReview> findByStatusIsSubmitted();
    List<DiningReview> findByStatusIsPending();
    List<DiningReview> findByStatusIsAccepted();
    List<DiningReview> findByStatusIsRejected();

    Optional<DiningReview> findByIdAndStatusIsSubmitted(Long id);
}
