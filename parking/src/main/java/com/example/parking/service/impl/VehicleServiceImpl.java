package com.example.parking.service.impl;

import com.example.parking.common.response.PageResponse;
import com.example.parking.dto.request.VehicleCreateRequest;
import com.example.parking.dto.response.VehicleResponse;
import com.example.parking.enums.VehicleType;
import com.example.parking.models.Vehicle;
import com.example.parking.repository.VehicleRepository;
import com.example.parking.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getVehicleType());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return VehicleResponse.builder()
                .id(savedVehicle.getId())
                .licensePlate(savedVehicle.getLicensePlate())
                .color(savedVehicle.getColor())
                .vehicleType(savedVehicle.getType())
                .build();
    }

    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    ) {

        if (page < 0) {
            page = 0;
        }

        Sort sort = Sort.unsorted();

        if (sortBy != null
                && !sortBy.isBlank()
                && direction != null
                && !direction.isBlank()) {

            Sort.Direction sortDirection =
                    Sort.Direction.fromString(direction);

            sort = Sort.by(sortDirection, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<VehicleResponse> responsePage =
                vehicleRepository.findAllByKeyword(keyword, pageable);

        return PageResponse.<VehicleResponse>builder()
                .items(responsePage.getContent())
                .page(responsePage.getNumber())
                .size(responsePage.getSize())
                .totalItems(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .isLast(responsePage.isLast())
                .build();
    }
}