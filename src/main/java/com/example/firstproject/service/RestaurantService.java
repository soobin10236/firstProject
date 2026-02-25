package com.example.firstproject.service;

import com.example.firstproject.domain.Restaurant;
import java.util.List;
import java.util.Map;

public interface RestaurantService {
    Map<String, List<Restaurant>> getRecommendationsByCategories(List<String> gus);
    Map<String, List<Restaurant>> getRecommendations(List<String> gus, List<String> categories);
    Restaurant getRandomRecommendation();
}
