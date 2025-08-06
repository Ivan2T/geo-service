package com.social.network.geo_service.repository;

import com.social.network.geo_service.entity.City;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CityRepository extends ReactiveCrudRepository<City, UUID> {
}