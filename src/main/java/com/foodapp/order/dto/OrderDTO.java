package com.foodapp.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


public class OrderDTO {
    
    private Integer orderId;
    private List<FoodItemDTO> foodItemList;
    private RestaurantDTO restaurant;
    private UserDTO user;

    public OrderDTO() {
    }

    public OrderDTO(Integer orderId, List<FoodItemDTO> foodItemList, RestaurantDTO restaurant, UserDTO user) {
        this.orderId = orderId;
        this.foodItemList = foodItemList;
        this.restaurant = restaurant;
        this.user = user;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public List<FoodItemDTO> getFoodItemList() {
        return foodItemList;
    }

    public RestaurantDTO getRestaurant() {
        return restaurant;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setFoodItemList(List<FoodItemDTO> foodItemList) {
        this.foodItemList = foodItemList;
    }

    public void setRestaurant(RestaurantDTO restaurant) {
        this.restaurant = restaurant;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }
}
