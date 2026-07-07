package com.example.parking.dto.request;

import com.example.parking.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleCreateRequest {

    private String licensePlate;

    private String color;

    private VehicleType vehicleType;
}