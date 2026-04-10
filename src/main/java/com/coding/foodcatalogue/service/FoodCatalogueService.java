package com.coding.foodcatalogue.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.coding.foodcatalogue.dto.FoodCatalogueBean;
import com.coding.foodcatalogue.dto.FoodItemDto;
import com.coding.foodcatalogue.dto.Restaurant;
import com.coding.foodcatalogue.entity.FoodItem;
import com.coding.foodcatalogue.mapper.FoodCatalogueMapper;
import com.coding.foodcatalogue.repo.FoodCatalogueRepo;

@Service
public class FoodCatalogueService {
	@Autowired
	private FoodCatalogueRepo foodCatalogueRepo;
	@Autowired
	private RestTemplate restTemplate;

	public FoodItemDto addFood(FoodItemDto dto) {

		FoodItem item = foodCatalogueRepo.save(FoodCatalogueMapper.INSTANCE.mapDtotoBean(dto));

		return FoodCatalogueMapper.INSTANCE.mapBeantoDto(item);

	}

	public FoodCatalogueBean findByRestaurantID(Integer id) {

		List<FoodItem> list = foodCatalogueRepo.findByRestaurantID(id);
		List<FoodItemDto> ress = new ArrayList<>();
		for (FoodItem foodItem : list) {
			FoodItemDto res = new FoodItemDto();
			BeanUtils.copyProperties(foodItem, res);
			ress.add(res);
		}
		Restaurant rest = restTemplate.getForObject("http://restaurentList/api/restaurant/findbyId/" + id,
				Restaurant.class);

		FoodCatalogueBean bean = new FoodCatalogueBean();
		BeanUtils.copyProperties(rest, bean);
		bean.setFoodItemList(ress);
		return bean;

	}

}
