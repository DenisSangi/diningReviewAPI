package com.example.diningReviewAPI.repositories;

import com.example.diningReviewAPI.model.Restaurant;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends CrudRepository<Restaurant, Integer> {

    //Restaurant createRestaurant(Restaurant restaurant);
    public Optional<Restaurant> getById(Long id);
    public Optional<Restaurant> getByNameAndZipCode(String name, String zipCode);
    public List<Restaurant> getByZipCodeOrderByDesc(String zipcode);

    List<Restaurant> getByZipCodeOrderByAsc(String zipcode);
}
