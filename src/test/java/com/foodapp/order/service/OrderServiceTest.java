package com.foodapp.order.service;


import com.foodapp.order.dto.*;
import com.foodapp.order.entity.Order;
import com.foodapp.order.mapper.OrderMapper;
import com.foodapp.order.repo.OrderRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    @Mock
    private OrderRepo orderRepo;

    @Mock
    SequenceGenerator sequenceGenerator;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSaveOrderInDB(){
        Integer mockOrderId = 1;
        OrderDTO mockOrderDTO = new OrderDTO();
        OrderDTOFromFE mockOrderDTOFromFE = new OrderDTOFromFE();

        List<FoodItemDTO> mockFoodItemList = List.of(
                new FoodItemDTO(1, "Item 1", "Description 1", true, 100.0, 1, 0),
                new FoodItemDTO(2, "Item 2", "Description 2", false, 200.0, 1, 0),
                new FoodItemDTO(3, "Item 3", "Description 3", true, 300.0, 1, 0)
        );

        RestaurantDTO mockRestaurantDTO = new RestaurantDTO();
        mockRestaurantDTO.setId(1);
        mockRestaurantDTO.setName("Restaurant 1");
        mockRestaurantDTO.setAddress("Address 1");
        mockRestaurantDTO.setCity("City 1");
        mockRestaurantDTO.setDescription("Description 1");

        UserDTO mockUserDTO = new UserDTO();
        mockUserDTO.setUserId(1);
        mockUserDTO.setUserName("User 1");
        mockUserDTO.setUserAddress("Address 1");
        mockUserDTO.setUserCity("City 1");
        mockUserDTO.setUserPassword("Password 1");

        mockOrderDTO.setOrderId(mockOrderId);
        mockOrderDTO.setUser(mockUserDTO);
        mockOrderDTO.setRestaurant(mockRestaurantDTO);
        mockOrderDTO.setFoodItemList(mockFoodItemList);

        mockOrderDTOFromFE.setUserId(1);
        mockOrderDTOFromFE.setRestaurant(mockRestaurantDTO);
        mockOrderDTOFromFE.setFoodItemList(mockFoodItemList);

        // ✅ Mock all external dependencies
        when(sequenceGenerator.generateNextOrderId()).thenReturn(mockOrderId);
        when(restTemplate.getForObject("http://USERINFO-SERVICE/user/fetchById/" + mockOrderDTOFromFE.getUserId(), UserDTO.class))
                .thenReturn(mockUserDTO);
        when(orderRepo.save(any(Order.class))).thenReturn(new Order(mockOrderId, mockFoodItemList, mockRestaurantDTO, mockUserDTO));
        when(orderMapper.mapOrderToOrderDTO(any(Order.class))).thenReturn(mockOrderDTO);

        // Act
        OrderDTO savedOrderDTO = orderService.saveOrderInDB(mockOrderDTOFromFE);

        assertEquals(savedOrderDTO.getRestaurant().getAddress(),
                mockOrderDTO.getRestaurant().getAddress());
        assertEquals(savedOrderDTO.getRestaurant().getId(),
                mockOrderDTO.getRestaurant().getId());
        assertEquals(savedOrderDTO.getRestaurant().getName(),
                mockOrderDTO.getRestaurant().getName());
        assertEquals(savedOrderDTO.getUser().getUserId(),
                mockOrderDTO.getUser().getUserId());
        assertEquals(savedOrderDTO.getUser().getUserName(),
                mockOrderDTO.getUser().getUserName());
        assertEquals(savedOrderDTO.getUser().getUserId(),
                mockOrderDTO.getUser().getUserId());
        assertEquals(savedOrderDTO.getFoodItemList().size(),
                mockOrderDTO.getFoodItemList().size());
        assertEquals(savedOrderDTO.getOrderId(),
                mockOrderDTO.getOrderId());

        //verify that the repository method was called
        verify(sequenceGenerator, times(1)).generateNextOrderId();
        verify(orderRepo,times(1)).save(any(Order.class));
        verify(restTemplate,times(1))
                .getForObject("http://USERINFO-SERVICE/user/fetchById/"+mockOrderDTOFromFE.getUserId(),UserDTO.class);
        verify(orderMapper,times(1)).mapOrderToOrderDTO(any(Order.class));
    }


}
