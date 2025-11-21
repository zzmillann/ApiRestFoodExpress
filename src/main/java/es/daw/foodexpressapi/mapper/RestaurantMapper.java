package es.daw.foodexpressapi.mapper;


import es.daw.foodexpressapi.dto.RestaurantDTO;
import es.daw.foodexpressapi.entity.Restaurant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {


    Restaurant toEntity(RestaurantDTO dto);
    RestaurantDTO toDto(Restaurant entity);
    List<RestaurantDTO> toDto(List<Restaurant> entity);
    List<Restaurant> toEntity(List<RestaurantDTO> dto);




}
