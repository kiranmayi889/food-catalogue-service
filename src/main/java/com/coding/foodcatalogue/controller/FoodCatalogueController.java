package com.coding.foodcatalogue.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coding.foodcatalogue.dto.FoodCatalogueBean;
import com.coding.foodcatalogue.dto.FoodItemDto;
import com.coding.foodcatalogue.service.FoodCatalogueService;

@RestController
@RequestMapping("api/food")
@CrossOrigin("*")
public class FoodCatalogueController {

	@Autowired
	private FoodCatalogueService foodCatalogueService;

	@PostMapping("/addFood")
	public ResponseEntity<FoodItemDto> addFood(@RequestBody FoodItemDto dto) {
		

		return new ResponseEntity<FoodItemDto>(foodCatalogueService.addFood(dto), HttpStatus.OK);
	}

	@GetMapping("/fetchFood/{restaurantID}")
	public ResponseEntity<FoodCatalogueBean> addFood(@PathVariable Integer restaurantID) {

		return new ResponseEntity<FoodCatalogueBean>(foodCatalogueService.findByRestaurantID(restaurantID),
				HttpStatus.ACCEPTED);
	}

}
