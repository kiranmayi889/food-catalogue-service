package com.coding.foodcatalogue.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.coding.foodcatalogue.dto.FoodItemDto;
import com.coding.foodcatalogue.entity.FoodItem;

@Mapper
public interface FoodCatalogueMapper {
	FoodCatalogueMapper INSTANCE = Mappers.getMapper(FoodCatalogueMapper.class);

	FoodItem mapDtotoBean(FoodItemDto dto);

	FoodItemDto mapBeantoDto(FoodItem bean);

}
