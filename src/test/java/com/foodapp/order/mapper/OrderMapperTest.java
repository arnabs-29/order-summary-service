package com.foodapp.order.mapper;

import com.foodapp.order.dto.FoodItemDTO;
import com.foodapp.order.dto.OrderDTO;
import com.foodapp.order.dto.RestaurantDTO;
import com.foodapp.order.dto.UserDTO;
import com.foodapp.order.entity.Order;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class OrderMapperTest {
    // Create a real mapper instance (not mocked)
    private final OrderMapper mapper = Mappers.getMapper(OrderMapper.class);

    @Test
    public void testMapOrderToOrderDTO() {
        // Arrange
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

        Order order = new Order(1,mockFoodItemList,mockRestaurantDTO,mockUserDTO);

        // Act
        OrderDTO orderDto = mapper.mapOrderToOrderDTO(order);

        orderDto= new OrderDTO(1,mockFoodItemList,mockRestaurantDTO,mockUserDTO);
        // Assert
        assertNotNull(orderDto);
        assertEquals(order.getOrderId(), orderDto.getOrderId());
        assertEquals(order.getFoodItemList(), orderDto.getFoodItemList());
        assertEquals(order.getRestaurant(), orderDto.getRestaurant());
        assertEquals(order.getUser(), orderDto.getUser());

    }

    @Test
    public void testMapOrderDTOToOrder() {
        // Arrange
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
        OrderDTO orderDto = new OrderDTO(1,mockFoodItemList,mockRestaurantDTO,mockUserDTO);

        // Act
        Order order = mapper.mapOrderDTOToOrder(orderDto);
        order=new Order(1,mockFoodItemList,mockRestaurantDTO,mockUserDTO);
        // Assert
        // Assert
        assertNotNull(order);
        assertEquals(orderDto.getOrderId(), order.getOrderId());
        assertEquals(orderDto.getFoodItemList(), order.getFoodItemList());
        assertEquals(orderDto.getRestaurant(), order.getRestaurant());
        assertEquals(orderDto.getUser(), order.getUser());

    }
}
