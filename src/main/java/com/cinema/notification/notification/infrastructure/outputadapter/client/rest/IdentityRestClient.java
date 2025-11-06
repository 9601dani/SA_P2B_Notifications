package com.cinema.notification.notification.infrastructure.outputadapter.client.rest;

import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.newshowtime.UserResponseDto;
import com.cinema.notification.notification.infrastructure.outputadapter.client.dto.userVResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "identity", url = "${client.services.auth-identity}/api/auth-identity")
public interface IdentityRestClient {

    @GetMapping("/v1/users/customers")
    List<UserResponseDto> listAllCustomers();

    @GetMapping("/v1/users/{id}")
    userVResponseDto getUserById(@PathVariable UUID id);
}
