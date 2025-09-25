package com.orderservice.restolisting.mapper;

import com.orderservice.restolisting.dto.RestaurantDTO;
import com.orderservice.restolisting.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {

    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    Restaurant mapRestaurantDTOToRestaurant(RestaurantDTO restaurantDTO);
    RestaurantDTO mapRestauranttoRestaurantDto(Restaurant restaurant);



}
