package com.codedecode.order.controller;

import com.codedecode.order.dto.OrderDTO;
import com.codedecode.order.dto.OrderDTOFromFrontEnd;
import com.codedecode.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFrontEnd orderDTOFromFrontEnd){
        return orderService.saveOrder(orderDTOFromFrontEnd);
    }

 /*   @GetMapping("/fetchRestaurantFoodItem/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantFoodItem(@PathVariable Integer restaurantId){
        return foodCatalogueService.fetchRestaurantFoodItem(restaurantId);
    }*/
}
