package com.cinema.notification.notification.application.usecase.newpromotion;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record NewPromotionCaseDto(
        UUID cinemaId,
        UUID targetId,
        String targetType,
        String title,
        String description,
        BigDecimal discountPercentage,
        String userName,
        String cinemaName,
        String userEmail,
        String nameTarget,
        String imageUrl,
        LocalDate startDate,
        LocalDate endDate
) {

    public NewPromotionCaseDto addData(String imageUrl, String userEmail, String nameTarget, String cinemaName, String userName){
        return NewPromotionCaseDto.builder()
                .cinemaId(cinemaId)
                .targetId(targetId)
                .targetType(targetType)
                .title(title)
                .description(description)
                .discountPercentage(discountPercentage)
                .userName(userName)
                .cinemaName(cinemaName)
                .userEmail(userEmail)
                .nameTarget(nameTarget)
                .imageUrl(imageUrl)
                .startDate(startDate)
                .endDate(endDate)
                .build();
    }
}
