package com.sparta.deliverymanagerservice.controller;

import com.sparta.deliverymanagerservice.dto.request.CreateDeliveryManagerReqDto;
import com.sparta.deliverymanagerservice.dto.response.CreateDeliveryManagerResDto;
import com.sparta.deliverymanagerservice.global.response.ApiResponse;
import com.sparta.deliverymanagerservice.service.DeliveryManagerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/delivery-managers")
@RequiredArgsConstructor
public class DeliveryManagerController {

    private final DeliveryManagerService deliveryManagerService;

    @PostMapping
    public ApiResponse<CreateDeliveryManagerResDto> createDeliveryManager(
            @Valid @RequestBody CreateDeliveryManagerReqDto requestDto
    ) {
        return new ApiResponse<>(CreateDeliveryManagerResDto.from
                (deliveryManagerService.createDeliveryManager(requestDto))
        );
    }
}
