package com.example.parking.controller;

import com.example.parking.common.response.ApiResponse;
import com.example.parking.dto.request.TicketRequest;
import com.example.parking.dto.response.TicketResponse;
import com.example.parking.dto.response.TicketSummaryResponse;
import com.example.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService parkingService;

    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(
            @RequestBody TicketRequest request
    ) {

        TicketResponse response = parkingService.checkIn(request);

        ApiResponse<TicketResponse> apiResponse =
                ApiResponse.<TicketResponse>builder()
                        .success(true)
                        .message("Vehicle checked in successfully")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(
            @PathVariable Long vehicleId
    ) {

        TicketResponse response =
                parkingService.checkOut(vehicleId);

        ApiResponse<TicketResponse> apiResponse =
                ApiResponse.<TicketResponse>builder()
                        .success(true)
                        .message("Vehicle checked out successfully")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> getTodaySummary() {

        List<TicketSummaryResponse> result =
                parkingService.getTodayTicketSummary();

        ApiResponse<List<TicketSummaryResponse>> response =
                ApiResponse.<List<TicketSummaryResponse>>builder()
                        .success(true)
                        .message("Get ticket summary successfully")
                        .data(result)
                        .build();

        return ResponseEntity.ok(response);

    }

}