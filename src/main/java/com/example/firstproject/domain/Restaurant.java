package com.example.firstproject.domain;

public record Restaurant(
    String name,
    String category,
    String gu,
    String address,
    String rating,
    String description,
    String priceRange,
    String openingHours
) {}
