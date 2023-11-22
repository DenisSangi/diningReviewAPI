package com.example.diningReviewAPI.controllers;

import com.example.diningReviewAPI.model.DiningReview;
import com.example.diningReviewAPI.model.Restaurant;
import com.example.diningReviewAPI.model.User;
import com.example.diningReviewAPI.enums.Status;
import com.example.diningReviewAPI.repositories.DiningReviewRepository;
import com.example.diningReviewAPI.repositories.RestaurantRepository;
import com.example.diningReviewAPI.repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.example.diningReviewAPI.enums.Status.*;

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
    public User addUser(@RequestBody User user) throws Exception {
        Optional<User> userToAddOptional = this.userRepository.findByName(user.getName());

        if (userToAddOptional.isPresent()) {
            throw new Exception("User already exists");
        } else {
            return this.userRepository.save(user);
        }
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

    @GetMapping("/review/{id}")
    public Optional<DiningReview> getReviewById(@PathVariable("id") Long id) {
        return this.diningReviewRepository.findById(Math.toIntExact(id));
    }

    @PostMapping("review/create")
    public DiningReview addReview(@RequestBody DiningReview diningReview) {
        return this.diningReviewRepository.save(diningReview);
    }

    @GetMapping("review/status_pending")
    public Iterable<DiningReview> getAllPendingReviews() {
        return this.diningReviewRepository.getByStatusIsPending();
    }

    @PutMapping("/review/{id}/approve")
    public DiningReview approveReview(@PathVariable("id") Long id) {
        Optional<DiningReview> reviewToApproveOptional = this.diningReviewRepository.findById(Math.toIntExact(id));
        if (!reviewToApproveOptional.isPresent()) {
            return null;
        }
        DiningReview diningReviewToApprove = reviewToApproveOptional.get();
        if (diningReviewToApprove.getStatus() == PENDING || diningReviewToApprove.getStatus() == SUBMITTED) {
            diningReviewToApprove.setStatus(ACCEPTED);
            this.diningReviewRepository.save(diningReviewToApprove);
        }
        return diningReviewToApprove;
    }

    @PutMapping("/review/{id}/reject")
    public DiningReview rejectReview(@PathVariable("id") Long id) {
        Optional<DiningReview> reviewToRejectOptional = this.diningReviewRepository.findById(Math.toIntExact(id));
        if (!reviewToRejectOptional.isPresent()) {
            return null;
        }
        DiningReview diningReviewToReject = reviewToRejectOptional.get();
        if (diningReviewToReject.getStatus() == PENDING || diningReviewToReject.getStatus() == SUBMITTED) {
            diningReviewToReject.setStatus(REJECTED);
            this.diningReviewRepository.save(diningReviewToReject);
        }
        return diningReviewToReject;
    }

    @GetMapping("/review/accepted/restaurant/{restaurantId}")
    public Iterable<DiningReview> searchRestaurantByIdAndStatusIsAccepted(@PathVariable("restaurantId") Long restaurantId, @RequestParam Status status) {
        return this.diningReviewRepository.getByRestaurantIdAndStatusIsAccepted(restaurantId, ACCEPTED);
    }

    @GetMapping("/restaurant")
    public Iterable<Restaurant> getAllRestaurant() {
        return this.restaurantRepository.findAll();
    }

    @PostMapping("/restaurant")
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant) throws Exception {
        Optional<Restaurant> restaurantToAddOptional = this.restaurantRepository.getByNameAndZipCode(restaurant.getName(), restaurant.getZipcode());
        if (restaurantToAddOptional.isPresent()) {
            throw new Exception("Restaurant already exists");
        } else {
            return this.restaurantRepository.save(restaurant);
        }
    }

    @GetMapping("/restaurant/{id}")
    public Optional<Restaurant> findRestaurantById(@PathVariable("id") Long id) {
        return this.restaurantRepository.getById(id);
    }

    @GetMapping("restaurant/search")
    public List<Restaurant> searchRestaurant(@RequestParam(required = false) String zipcode, @RequestParam(required = false) Float allergyPeanutScore, @RequestParam(required = false) Float allergyEggScore, @RequestParam(required = false) Float allergyDairyScore) throws Exception {
        List<Restaurant> restaurantList = null;
        if (Objects.nonNull(zipcode)) {
            if (Objects.nonNull(allergyPeanutScore)) {
                restaurantList = this.restaurantRepository.getByZipCodeOrderByDesc(zipcode);
            } else if (Objects.nonNull(allergyDairyScore)) {
                restaurantList = this.restaurantRepository.getByZipCodeOrderByDesc(zipcode);
            } else if (Objects.nonNull(allergyEggScore)) {
                restaurantList = this.restaurantRepository.getByZipCodeOrderByDesc(zipcode);
            }
        }
        else {
            throw new Exception("This query is not supported! Try a different combination of search parameters.");
        }
        return restaurantList;
    }

}
