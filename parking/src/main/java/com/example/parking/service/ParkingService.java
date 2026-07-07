package com.example.parking.service;

import com.example.parking.dto.request.TicketRequest;
import com.example.parking.dto.response.TicketResponse;
import com.example.parking.dto.response.TicketSummaryResponse;

import java.util.List;

public interface ParkingService {

    TicketResponse checkIn(
            TicketRequest request
    );

    TicketResponse checkOut(
            Long vehicleId
    );
    List<TicketSummaryResponse> getTodayTicketSummary();

}
