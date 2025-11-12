package com.sparta.deliverymanagerservice.controller;

import com.sparta.deliverymanagerservice.dto.request.GetCurrentDeliveryManagerIdReqDto;
import com.sparta.deliverymanagerservice.dto.request.GetNextDeliveryManagerIdReqDto;
import com.sparta.deliverymanagerservice.dto.response.GetCurrentDeliveryManagerIdResDto;
import com.sparta.deliverymanagerservice.dto.response.GetNextDeliveryManagerIdResDto;
import com.sparta.deliverymanagerservice.global.response.ApiResponse;
import com.sparta.deliverymanagerservice.service.RotationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/delivery-managers/rotation")
@RequiredArgsConstructor
public class RotationController {

    private final RotationService rotationService;

    @PostMapping("/current")
    public ApiResponse<GetCurrentDeliveryManagerIdResDto> getCurrentDeliveryManagerId(
            @Valid @RequestBody GetCurrentDeliveryManagerIdReqDto requestDto
    ) {
        return new ApiResponse<>(rotationService.getCurrentManagerId(requestDto));
    }

    @PostMapping("/next")
    public ApiResponse<GetNextDeliveryManagerIdResDto> getNextDeliveryManagerId(
            @Valid @RequestBody GetNextDeliveryManagerIdReqDto requestDto
    ) {
        return new ApiResponse<>(rotationService.getNextDeliveryManagerId(requestDto));
    }
}
