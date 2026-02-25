package com.example.firstproject.service;

import com.example.firstproject.domain.Restaurant;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class LocalRestaurantService implements RestaurantService {

    private static final List<Restaurant> DATA = Arrays.asList(
        new Restaurant("진미평양냉면", "한식", "강남구", "서울 강남구 학동로 305-3", "4.5", "깔끔한 육수의 평양냉면 맛집", "1.5만~3만", "11:00 - 21:30"),
        new Restaurant("뜨락", "한식", "강남구", "서울 강남구 영동대로142길 13-3", "4.7", "수요미식회에 나온 안심 맛집", "5만~10만", "11:30 - 22:00"),
        new Restaurant("스시효", "일식", "강남구", "서울 강남구 선릉로148길 19", "4.8", "안효주 셰프의 프리미엄 스시", "10만+", "12:00 - 22:00"),
        new Restaurant("우래옥", "한식", "중구", "서울 중구 창경궁로 62-29", "4.6", "역사와 전통의 평양냉면", "1.6만~4만", "11:20 - 21:00"),
        new Restaurant("란주라민", "중식", "중구", "서울 중구 소공로 107", "4.3", "도삭면으로 유명한 맛집", "1만~2만", "11:00 - 21:00"),
        new Restaurant("중앙해장", "한식", "강남구", "서울 강남구 영동대로106길 17", "4.6", "곱창전골과 해장국 끝판왕", "1.5만~6만", "24시간 영업"),
        new Restaurant("쿠이신보", "일식", "마포구", "서울 마포구 양화로6길 38", "4.5", "짚불구이가 매력적인 이자카야", "2만~5만", "17:30 - 01:00"),
        new Restaurant("오레노라면", "일식", "마포구", "서울 마포구 독막로6길 14", "4.7", "진한 토리파이탄 라멘 맛집", "1.1만", "11:00 - 21:00"),
        new Restaurant("진진", "중식", "마포구", "서울 마포구 잔다리로 123", "4.4", "멘보샤가 일품인 중식당", "3만~6만", "12:00 - 21:00"),
        new Restaurant("찬양집", "한식", "종로구", "서울 종로구 돈화문로11다길 5", "4.4", "해물칼국수가 유명한 노포", "0.8만", "10:00 - 21:00"),
        new Restaurant("미진", "한식", "종로구", "서울 종로구 종로 19", "4.5", "광화문 메밀국수의 성지", "1.1만~2만", "10:30 - 21:00"),
        new Restaurant("버드나무집", "한식", "서초구", "서울 서초구 효령로 434", "4.6", "갈비탕과 소갈비가 일품", "3만~10만", "11:00 - 21:30"),
        new Restaurant("진미칠불사", "한식", "서초구", "서울 서초구 사평대로 349", "4.3", "정갈한 한식 상차림", "2만~4만", "11:00 - 22:00"),
        new Restaurant("벽제갈비", "한식", "송파구", "서울 송파구 양재대로 1141", "4.7", "프리미엄 한우 갈비 전문점", "10만+", "11:30 - 22:00"),
        new Restaurant("군자대한곱창", "한식", "송파구", "서울 송파구 백제고분로7길 24", "4.4", "화사의 곱창 먹방으로 유명한 곳", "2만~4만", "16:00 - 02:00"),
        new Restaurant("오근내닭갈비", "한식", "용산구", "서울 용산구 이촌로29길 15", "4.5", "춘천 스타일의 맛있는 닭갈비", "1.4만~3만", "11:30 - 22:30"),
        new Restaurant("바바라스키친", "양식", "용산구", "서울 용산구 대사관로5길 17", "4.4", "매콤한 짜장떡볶이가 별미", "1.5만~3만", "11:30 - 21:30"),
        new Restaurant("희정식당", "한식", "영등포구", "서울 영등포구 여의나루로 117", "4.3", "여의도 부대찌개의 터줏대감", "1만~2만", "10:00 - 22:00"),
        new Restaurant("다도해수산", "일식", "영등포구", "서울 영등포구 국회대로72길 11", "4.2", "싱싱한 회와 해산물 전문점", "3만~7만", "11:30 - 22:00"),
        new Restaurant("엘림들깨수제비", "한식", "강북구", "서울 강북구 삼각산로 67", "4.6", "고소한 들깨수제비가 일품인 곳", "1만", "11:30 - 21:00"),
        new Restaurant("황주집", "한식", "강북구", "서울 강북구 도봉로 358", "4.5", "오랜 전통의 소곱창 전문점", "2만~5만", "12:00 - 23:00"),
        new Restaurant("대보명가", "한식", "강북구", "서울 강북구 4.19로 69", "4.4", "건강한 약초밥 전문점", "1.5만~3만", "11:00 - 21:00"),
        new Restaurant("풍성식당", "한식", "강북구", "서울 강북구 노해로 51", "4.3", "가성비 좋은 백반집", "0.8만~1.5만", "10:00 - 20:00"),
        new Restaurant("초당두부", "한식", "강북구", "서울 강북구 4.19로 37", "4.2", "담백한 두부 요리 전문점", "1만~2만", "10:30 - 21:00"),
        new Restaurant("장미원횟집", "일식", "강북구", "서울 강북구 삼양로 441", "4.3", "푸짐한 스끼다시가 나오는 횟집", "3만~8만", "12:00 - 22:30"),
        new Restaurant("춘천막국수", "한식", "강북구", "서울 강북구 한천로 1157", "4.4", "시원한 막국수 맛집", "0.9만~1.5만", "11:00 - 21:00"),
        new Restaurant("강북민물장어", "한식", "강북구", "서울 강북구 노해로 17", "4.5", "기력 회복에 좋은 장어구이", "3만~6만", "11:30 - 22:00"),
        new Restaurant("북서울꿈의숲 중식당", "중식", "강북구", "서울 강북구 월계로 173", "4.1", "나들이 후 들르기 좋은 중식당", "1만~3만", "11:00 - 21:00"),
        new Restaurant("포코포코", "양식", "강북구", "서울 강북구 도봉로8길 25", "4.2", "수유역 근처 분위기 좋은 파스타집", "1.5만~3만", "11:30 - 22:00")
    );

    @Override
    public Map<String, List<Restaurant>> getRecommendationsByCategories(List<String> gus) {
        return DATA.stream()
            .filter(r -> gus.contains(r.gu()))
            .collect(Collectors.groupingBy(Restaurant::category));
    }

    @Override
    public Map<String, List<Restaurant>> getRecommendations(List<String> gus, List<String> categories) {
        return DATA.stream()
            .filter(r -> gus.contains(r.gu()))
            .filter(r -> categories == null || categories.isEmpty() || categories.contains(r.category()))
            .collect(Collectors.groupingBy(Restaurant::category));
    }

    @Override
    public Restaurant getRandomRecommendation() {
        return DATA.get(new Random().nextInt(DATA.size()));
    }
}
