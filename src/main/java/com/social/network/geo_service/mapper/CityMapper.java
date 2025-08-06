package com.social.network.geo_service.mapper;

import com.social.network.geo_service.dto.CityDto;
import com.social.network.geo_service.entity.City;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CityMapper {
    CityDto toDto(City city);
    List<CityDto> toDtoList(List<City>  cities);
}