package com.orderservice.restolisting.service;

import com.orderservice.restolisting.dto.RestaurantDTO;
import com.orderservice.restolisting.entity.Restaurant;
import com.orderservice.restolisting.mapper.RestaurantMapper;
import com.orderservice.restolisting.repo.RestaurantRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    @Autowired
    RestaurantRepo restaurantRepo;

    public List<RestaurantDTO> findAllRestaurants() {
        //return restaurantRepo.findAll().stream().map(restaurant -> new RestaurantDTO(restaurant.getId(), restaurant.getName(), restaurant.getAddress(), restaurant.getCity(), restaurant.getRestaurantDescription())).toList();
        List<Restaurant> allRestaurants = restaurantRepo.findAll();
        return allRestaurants.stream().map(restaurant -> RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDto(restaurant)).collect(Collectors.toList());
    }

    public RestaurantDTO addRestaurant(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = RestaurantMapper.INSTANCE.mapRestaurantDTOToRestaurant(restaurantDTO);
        Restaurant savedRestaurant = restaurantRepo.save(restaurant);
        return RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDto(savedRestaurant);
    }

    public boolean deleteRestaurant(Long id) {
        restaurantRepo.deleteById(id);
        return true;
    }

    public RestaurantDTO updateRestaurant(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = RestaurantMapper.INSTANCE.mapRestaurantDTOToRestaurant(restaurantDTO);
        Restaurant updatedRestaurant =  restaurantRepo.save(restaurant);
        return RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDto(updatedRestaurant);
    }

    public ResponseEntity<RestaurantDTO> getRestaurantById(Long id){
        Optional<Restaurant> restaurant = restaurantRepo.findById(id);
        if(!restaurant.isPresent()){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDto(restaurant.get()), HttpStatus.OK);
    }

}
