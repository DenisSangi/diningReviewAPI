package com.example.diningReviewAPI.controllers;

import com.example.diningReviewAPI.entities.DiningReview;
import com.example.diningReviewAPI.entities.Restaurant;
import com.example.diningReviewAPI.entities.User;
import com.example.diningReviewAPI.repositories.DiningReviewRepository;
import com.example.diningReviewAPI.repositories.RestaurantRepository;
import com.example.diningReviewAPI.repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api/dining_reviews")
public class DiningReviewController {

    private final DiningReviewRepository diningReviewRepository;
    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;

    public DiningReviewController(DiningReviewRepository diningReviewRepository, RestaurantRepository restaurantRepository, UserRepository userRepository) {
        this.diningReviewRepository = diningReviewRepository;
        this.restaurantRepository = restaurantRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/user")
    public Iterable<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @GetMapping("/user/{name}")
    public Optional<User> searchUser(@RequestParam() @PathVariable("name") String name) {
        return this.userRepository.findByName(name);
    }

    @PostMapping("/user/create")
    public User addUser(@RequestBody User user) {
        User newUser = this.userRepository.save(user);
        return newUser;
    }

    @PutMapping("/user/update/{name}")
    public User updateUser(@PathVariable("name") String name, @RequestBody User user) {
        Optional<User> userToUpdateOptional = this.userRepository.findByName(name);
        if (!userToUpdateOptional.isPresent()) {
            return null;
        }
        User userToUpdate = userToUpdateOptional.get();
        if (user.getName() != null && !Objects.equals(userToUpdate.getName(), user.getName())) {
            userToUpdate.setName(user.getName());
        }
        if (user.getCity() != null && !Objects.equals(userToUpdate.getCity(), user.getCity())) {
            userToUpdate.setCity(user.getCity());
        }
        if (user.getState() != null && !Objects.equals(userToUpdate.getState(), user.getState())) {
            userToUpdate.setState(user.getState());
        }
        if (user.getZipcode() != null && !Objects.equals(userToUpdate.getZipcode(), user.getZipcode())) {
            userToUpdate.setZipcode(user.getZipcode());
        }
        if (user.getHasPeanutAllergy() != null && userToUpdate.getHasPeanutAllergy() != user.getHasPeanutAllergy()) {
            userToUpdate.setHasPeanutAllergy(user.getHasPeanutAllergy());
        }
        if (user.getHasDairyAllergy() != null && userToUpdate.getHasDairyAllergy() != user.getHasDairyAllergy()) {
            userToUpdate.setHasDairyAllergy(user.getHasDairyAllergy());
        }
        if (user.getHasEggAllergy() != null && userToUpdate.getHasEggAllergy() != user.getHasEggAllergy()) {
            userToUpdate.setHasEggAllergy(user.getHasEggAllergy());
        }
        this.userRepository.save(userToUpdate);
        return userToUpdate;
    }

    @DeleteMapping("user/delete/{name}")
    public User deleteUser(@PathVariable("name") String name) {
        Optional<User> userToDeleteOptional = this.userRepository.findByName(name);
        if (!userToDeleteOptional.isPresent()) {
            return null;
        }
        User userToDelete = userToDeleteOptional.get();
        this.userRepository.delete(userToDelete);
        return userToDelete;
    }


    @GetMapping("/review")
    public Iterable<DiningReview> getAllDiningReviews() {
        return this.diningReviewRepository.findAll();
    }

    @GetMapping("/restaurant")
    public Iterable<Restaurant> getAllRestaurant() {
        return this.restaurantRepository.findAll();
    }

}
