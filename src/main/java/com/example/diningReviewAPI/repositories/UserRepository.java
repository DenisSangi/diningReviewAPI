package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.DiningReview;
import com.example.diningReviewAPI.entities.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Integer>
{
    public List<User> getByName(User user);
    User createUser(User user);
    User updateUser();
    public List<User> getByNameAndDiningReview(String name, DiningReview diningReview);

}
