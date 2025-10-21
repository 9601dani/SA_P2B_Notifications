package com.cinema.notification.notification.infrastructure.outputadapter.client.rest;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.CinemaResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.RoomResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "cinema", url = "${client.services.cinema}/api/cinema")
public interface CinemaResClient {

    @GetMapping("/v1/rooms/{id}")
    RoomResponseDto findRoomById(@PathVariable UUID id);

    @GetMapping("/v1/cinemas/{id}")
    CinemaResponseDto findCinemaById(@PathVariable UUID id);
}
