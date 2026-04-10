package com.coding.foodcatalogue.dto;

import lombok.Data;

public class FoodItemDto {

	private Integer foodItemID;

	private String itemName;

	private Double price;

	private boolean veg;

	private String itemDescription;

	private Integer restaurantID;

	private Integer quantity;

	public Integer getFoodItemID() {
		return foodItemID;
	}

	public void setFoodItemID(Integer foodItemID) {
		this.foodItemID = foodItemID;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public boolean isVeg() {
		return veg;
	}

	public void setVeg(boolean veg) {
		this.veg = veg;
	}

	public String getItemDescription() {
		return itemDescription;
	}

	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	public Integer getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(Integer restaurantID) {
		this.restaurantID = restaurantID;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	
}
