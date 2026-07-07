package com.example.parking.service;

import com.example.parking.common.response.PageResponse;
import com.example.parking.dto.request.VehicleCreateRequest;
import com.example.parking.dto.response.VehicleResponse;

public interface VehicleService {

    VehicleResponse createVehicle(VehicleCreateRequest request);

    PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    );
}