package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer>
{
    public Optional<User> findByName(String name);
    //User createUser(User user);
    //User updateUser();
    //public List<User> findByNameAndDiningReview(String name, Long id);

}
