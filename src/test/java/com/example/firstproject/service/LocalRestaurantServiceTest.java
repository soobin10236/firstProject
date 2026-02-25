package com.example.firstproject.service;

import com.example.firstproject.domain.Restaurant;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LocalRestaurantServiceTest {

    private final LocalRestaurantService service = new LocalRestaurantService();

    @Test
    @DisplayName("선택한 구의 맛집 데이터를 카테고리별로 그룹화하여 반환한다")
    void shouldReturnRecommendationsBySelectedGus() {
        // given
        List<String> selectedGus = Arrays.asList("강남구", "종로구");

        // when
        Map<String, List<Restaurant>> results = service.getRecommendationsByCategories(selectedGus);

        // then
        assertFalse(results.isEmpty());
        assertTrue(results.containsKey("한식"));
        
        // 각 식당이 선택된 구에 포함되는지 검증
        results.values().forEach(restaurants -> {
            restaurants.forEach(r -> {
                assertTrue(selectedGus.contains(r.gu()));
            });
        });
    }

    @Test
    @DisplayName("선택한 구에 맛집 데이터가 없으면 빈 맵을 반환한다")
    void shouldReturnEmptyMapWhenNoDataFound() {
        // given
        List<String> selectedGus = Arrays.asList("은평구"); // 현재 데이터에 없음

        // when
        Map<String, List<Restaurant>> results = service.getRecommendationsByCategories(selectedGus);

        // then
        assertTrue(results.isEmpty());
    }
}
