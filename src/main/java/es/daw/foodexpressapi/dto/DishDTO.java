package es.daw.foodexpressapi.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;


    @Data
    @Builder
    public class DishDTO {

        @NotBlank(message = "Name cant be null")
        private String name;

        private BigDecimal price;
        private String category;
        private String restaurantName;

    }








