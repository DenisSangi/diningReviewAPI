package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.entities.Restaurant;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface RestaurantRepository extends CrudRepository<Restaurant, Integer> {

    Restaurant createRestaurant(Restaurant restaurant);
    public List<Restaurant> getById(Long id);
    public List<Restaurant> getByZipCodeOrderByAllergyDesc(String zipCode);

}
