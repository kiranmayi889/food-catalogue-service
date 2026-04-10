package com.coding.foodcatalogue.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "fooditem")
public class FoodItem {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer foodItemID;

	private String itemName;

	private Double price;

	private boolean veg;

	private String itemDescription;

	private Integer restaurantID;

	@Column(nullable = false, columnDefinition = "INT DEFAULT 0")
	private Integer quantity;

}
