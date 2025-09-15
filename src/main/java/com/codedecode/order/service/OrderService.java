package com.codedecode.order.service;

import com.codedecode.order.dto.OrderDTO;
import com.codedecode.order.dto.OrderDTOFromFrontEnd;
import com.codedecode.order.dto.UserDTO;
import com.codedecode.order.entity.Order;
import com.codedecode.order.mapper.OrderMapper;
import com.codedecode.order.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderRepo orderRepo;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    SequenceGenerator sequenceGenerator;


    public ResponseEntity<OrderDTO> saveOrder(OrderDTOFromFrontEnd orderDTOFromFrontEnd) {
        Integer newOrderId =  sequenceGenerator.generateNextOrderId();
        UserDTO userDTO = fetchUserDetailsForUserId(orderDTOFromFrontEnd.getUserId());

        Order orderToBeSaved = new Order(newOrderId, orderDTOFromFrontEnd.getFoodItemList(), orderDTOFromFrontEnd.getRestaurant(), userDTO);
        Order savedOrder = orderRepo.save(orderToBeSaved);
        return new ResponseEntity<>(OrderMapper.INSTANCE.mapOrderToOrderDto(savedOrder), HttpStatus.OK);

    }

    private UserDTO fetchUserDetailsForUserId(Integer userId) {
      return  restTemplate.getForObject("http://USER-SERVICE/user/fetchUserDetailsById/"+userId, UserDTO.class);
    }
}
