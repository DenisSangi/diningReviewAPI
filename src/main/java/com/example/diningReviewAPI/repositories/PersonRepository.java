package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends CrudRepository<User, Integer>
{
    Optional<User> findById(Long id);
    Optional<User> findByName(String name);

}
