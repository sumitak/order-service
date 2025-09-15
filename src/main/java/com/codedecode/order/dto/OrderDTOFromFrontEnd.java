package com.codedecode.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTOFromFrontEnd {

    private List<FoodItemsDTO> foodItemList;
    private Restaurant restaurant;
    private Integer userId;
}
