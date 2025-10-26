package com.foodapp.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
public class OrderDTOFromFE {
    private List<FoodItemDTO> foodItemList;
    private Integer userId;
    private RestaurantDTO restaurant;

    public OrderDTOFromFE() {
    }

    public OrderDTOFromFE(List<FoodItemDTO> foodItemList, Integer userId, RestaurantDTO restaurant) {
        this.foodItemList = foodItemList;
        this.userId = userId;
        this.restaurant = restaurant;
    }

    public List<FoodItemDTO> getFoodItemList() {
        return foodItemList;
    }

    public Integer getUserId() {
        return userId;
    }

    public RestaurantDTO getRestaurant() {
        return restaurant;
    }

    public void setFoodItemList(List<FoodItemDTO> foodItemList) {
        this.foodItemList = foodItemList;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public void setRestaurant(RestaurantDTO restaurant) {
        this.restaurant = restaurant;
    }
}
