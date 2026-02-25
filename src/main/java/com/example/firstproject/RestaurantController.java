package com.example.firstproject;

import com.example.firstproject.service.RestaurantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Arrays;
import java.util.List;

@Controller
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final List<String> seoulGus = Arrays.asList(
        "강남구", "강동구", "강북구", "강서구", "관악구", "광진구", "구로구", "금천구", 
        "노원구", "도봉구", "동대문구", "동작구", "마포구", "서대문구", "서초구", 
        "성동구", "성북구", "송파구", "양천구", "영등포구", "용산구", "은평구", 
        "종로구", "중구", "중랑구"
    );

    private final List<String> categories = Arrays.asList("한식", "일식", "중식", "양식");

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping("/")
    public String index(@RequestParam(value = "error", required = false) String error, Model model) {
        model.addAttribute("gus", seoulGus);
        model.addAttribute("categories", categories);
        if (error != null) {
            model.addAttribute("errorMessage", "최소 하나 이상의 지역을 선택해주세요!");
        }
        return "index";
    }

    @GetMapping("/random")
    public String random(Model model) {
        var restaurant = restaurantService.getRandomRecommendation();
        model.addAttribute("rest", restaurant);
        return "random";
    }

    @GetMapping("/recommend")
    public String recommend(
            @RequestParam(value = "selectedGus", required = false) List<String> selectedGus,
            @RequestParam(value = "selectedCategories", required = false) List<String> selectedCategories,
            Model model) {
        if (selectedGus == null || selectedGus.isEmpty()) {
            return "redirect:/?error=true";
        }
        var recommendations = restaurantService.getRecommendations(selectedGus, selectedCategories);
        model.addAttribute("recommendations", recommendations);
        model.addAttribute("selectedGus", selectedGus);
        model.addAttribute("selectedCategories", selectedCategories);
        return "list";
    }
}
