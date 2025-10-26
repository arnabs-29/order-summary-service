package com.foodapp.order.controller;

import com.foodapp.order.dto.*;
import com.foodapp.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OrderControllerTest {

    @InjectMocks
    OrderController orderController;

    @Mock
    OrderService orderService;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void testSaveOrder(){
        //create a restaurant to be saved
        OrderDTO mockOrderDTO = new OrderDTO();
        OrderDTOFromFE mockOrderDTOFromFE=new OrderDTOFromFE();
        List<FoodItemDTO> mockFoodItemList=List.of(
                new FoodItemDTO(1,"Item 1","Description 1",true,100.0,1,0),
                new FoodItemDTO(2,"Item 2","Description 2",false,200.0,1,0),
                new FoodItemDTO(3,"Item 3","Description 3",true,300.0,1,0)
        );
        RestaurantDTO mockRestaurantDTO=new RestaurantDTO();
        mockRestaurantDTO.setId(1);
        mockRestaurantDTO.setName("Restaurant 1");
        mockRestaurantDTO.setAddress("Address 1");
        mockRestaurantDTO.setCity("City 1");
        mockRestaurantDTO.setDescription("Description 1");

        UserDTO mockUserDTO=new UserDTO();
        mockUserDTO.setUserId(1);
        mockUserDTO.setUserName("User 1");
        mockUserDTO.setUserAddress("Address 1");
        mockUserDTO.setUserCity("City 1");
        mockUserDTO.setUserPassword("Password 1");

        mockOrderDTO.setOrderId(1);
        mockOrderDTO.setUser(mockUserDTO);
        mockOrderDTO.setRestaurant(mockRestaurantDTO);
        mockOrderDTO.setFoodItemList(mockFoodItemList);

        mockOrderDTOFromFE.setUserId(1);
        mockOrderDTOFromFE.setRestaurant(mockRestaurantDTO);
        mockOrderDTOFromFE.setFoodItemList(mockFoodItemList);

        //mock the service behaviour
        when(orderService.saveOrderInDB(mockOrderDTOFromFE)).thenReturn(mockOrderDTO);
        //call the controller method
        ResponseEntity<OrderDTO> response= orderController.saveOrder(mockOrderDTOFromFE);
        //Verify the response
        assertEquals(HttpStatus.CREATED,response.getStatusCode());
        assertEquals(mockOrderDTO,response.getBody());

        //Verify that the service method was called
        verify(orderService,times(1)).saveOrderInDB(mockOrderDTOFromFE);
    }
}
