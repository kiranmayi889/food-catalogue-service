package com.coding.foodcatalogue.dto;

import java.util.List;

public class FoodCatalogueBean {
	private int id;
	private String name;
	private String address;
	private String city;
	private String restaurantDescription;
	private List<FoodItemDto> foodItemList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getRestaurantDescription() {
		return restaurantDescription;
	}

	public void setRestaurantDescription(String restaurantDescription) {
		this.restaurantDescription = restaurantDescription;
	}

	public List<FoodItemDto> getFoodItemList() {
		return foodItemList;
	}

	public void setFoodItemList(List<FoodItemDto> foodItemList) {
		this.foodItemList = foodItemList;
	}

}
