package com.coding.foodcatalogue.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coding.foodcatalogue.entity.FoodItem;
import java.util.List;


@Repository
public interface FoodCatalogueRepo extends JpaRepository<FoodItem, Integer> {
	
	List<FoodItem> findByRestaurantID(Integer restaurantID);

}
