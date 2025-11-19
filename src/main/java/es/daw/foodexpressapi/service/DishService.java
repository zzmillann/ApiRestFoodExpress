package es.daw.foodexpressapi.service;

import es.daw.foodexpressapi.dto.DishDTO;
import es.daw.foodexpressapi.dto.RestaurantDTO;
import es.daw.foodexpressapi.entity.Dish;
import es.daw.foodexpressapi.entity.Restaurant;
import es.daw.foodexpressapi.repository.DishRepository;
import es.daw.foodexpressapi.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class DishService {


    private final DishRepository dishRepository;

    public List<DishDTO> getAllDishes(){
        return dishRepository.findAll().stream()
                .map(this::toDTO)
                .toList();

    }

    public DishDTO toDTO(Dish dish){
//        RestaurantDTO restaurantDTO = new RestaurantDTO();
//        restaurantDTO.setName(restaurant.getName());
//        restaurantDTO.setAddress(restaurant.getAddress());
//        restaurantDTO.setPhone(restaurant.getPhone());
//        return restaurantDTO;
        return DishDTO.builder()
                .name(dish.getName())
                .price(dish.getPrice())
                .category(dish.getCategory())
                .restaurantName(dish.getRestaurant().getName())
                .build();
    }



}


