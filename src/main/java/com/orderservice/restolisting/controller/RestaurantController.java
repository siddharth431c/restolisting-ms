package com.orderservice.restolisting.controller;

import com.orderservice.restolisting.dto.RestaurantDTO;
import com.orderservice.restolisting.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    RestaurantService restaurantService;

    @GetMapping("/fetchAllRestaurants")
    public ResponseEntity<List<RestaurantDTO>>fetchAllRestaurants(){
        List<RestaurantDTO> allRestaurants = restaurantService.findAllRestaurants();
        return ResponseEntity.ok(allRestaurants);
    }

    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantDTO> addRestaurant(@RequestBody RestaurantDTO restaurantDTO){
        return ResponseEntity.ok(restaurantService.addRestaurant(restaurantDTO));
    }

    @PostMapping("/updateRestaurant")
    public ResponseEntity<RestaurantDTO> updateRestaurant(@RequestBody RestaurantDTO restaurantDTO){
        return ResponseEntity.ok(restaurantService.updateRestaurant(restaurantDTO));
    }

    @GetMapping("/deleteRestaurant")
    public ResponseEntity<Boolean> deleteRestaurant(Long id){
        return ResponseEntity.ok(restaurantService.deleteRestaurant(id));
    }

    @GetMapping("/fetchRestrauntById")
    public ResponseEntity<RestaurantDTO> getRestaurantById(Long id){
        return restaurantService.getRestaurantById(id);
    }

}
