package com.foodapp.order.service;

import com.foodapp.order.dto.OrderDTO;
import com.foodapp.order.dto.OrderDTOFromFE;
import com.foodapp.order.dto.UserDTO;
import com.foodapp.order.entity.Order;
import com.foodapp.order.mapper.OrderMapper;
import com.foodapp.order.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final OrderRepo orderRepo;

    private final SequenceGenerator sequenceGenerator;

    private final RestTemplate restTemplate;

    private final OrderMapper orderMapper;

    @Autowired
    public OrderService(OrderRepo orderRepo, SequenceGenerator sequenceGenerator, RestTemplate restTemplate, OrderMapper orderMapper) {
        this.orderRepo = orderRepo;
        this.sequenceGenerator = sequenceGenerator;
        this.restTemplate = restTemplate;
        this.orderMapper = orderMapper;
    }

    public OrderDTO saveOrderInDB(OrderDTOFromFE orderDetails){
        Integer newOrderId= sequenceGenerator.generateNextOrderId();

        UserDTO userDTO=fetchUserDetailsFromUserId(orderDetails.getUserId());

        Order orderToBeSaved= new Order(newOrderId,orderDetails.getFoodItemList(),orderDetails.getRestaurant(),userDTO);
        orderRepo.save(orderToBeSaved);
        return orderMapper.mapOrderToOrderDTO(orderToBeSaved);
    }

    private UserDTO fetchUserDetailsFromUserId(Integer userId) {
        return restTemplate.getForObject("http://USERINFO-SERVICE/user/fetchById/"+userId,UserDTO.class);
    }
}
