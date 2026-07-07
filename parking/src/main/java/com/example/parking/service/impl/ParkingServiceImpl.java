package com.example.parking.service.impl;

import com.example.parking.dto.request.TicketRequest;
import com.example.parking.dto.response.TicketResponse;
import com.example.parking.dto.response.TicketSummaryResponse;
import com.example.parking.models.ParkingTicket;
import com.example.parking.models.Vehicle;
import com.example.parking.models.Zone;
import com.example.parking.repository.ParkingTicketRepository;
import com.example.parking.repository.VehicleRepository;
import com.example.parking.repository.ZoneRepository;
import com.example.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingServiceImpl implements ParkingService {

    private final VehicleRepository vehicleRepository;

    private final ZoneRepository zoneRepository;

    private final ParkingTicketRepository parkingTicketRepository;

    @Override
    @Transactional
    public TicketResponse checkIn(TicketRequest request) {

        // 1. Kiểm tra Vehicle tồn tại
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        // 2. Kiểm tra Zone tồn tại
        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() ->
                        new RuntimeException("Zone not found"));

        // 3. Kiểm tra Zone còn chỗ hay không
        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        // 4. Tạo ParkingTicket
        ParkingTicket parkingTicket = new ParkingTicket();

        parkingTicket.setVehicle(vehicle);

        parkingTicket.setZone(zone);

        parkingTicket.setCheckInTime(LocalDateTime.now());

        parkingTicket.setCheckOutTime(null);

        // 5. Cập nhật số chỗ đã dùng
        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        // 6. Lưu Zone
        zoneRepository.save(zone);

        // 7. Lưu Ticket
        ParkingTicket savedTicket =
                parkingTicketRepository.save(parkingTicket);

        // 8. Trả DTO
        return TicketResponse.builder()
                .id(savedTicket.getId())
                .licensePlate(vehicle.getLicensePlate())
                .zoneName(zone.getName())
                .checkInTime(savedTicket.getCheckInTime())
                .checkOutTime(savedTicket.getCheckOutTime())
                .build();
    }

    @Override
    @Transactional
    public TicketResponse checkOut(Long vehicleId) {

        // 1. Tìm vé chưa checkout
        ParkingTicket parkingTicket =
                parkingTicketRepository
                        .findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                        .orElseThrow(() ->
                                new RuntimeException("Parking ticket not found"));

        // 2. Cập nhật thời gian checkout
        parkingTicket.setCheckOutTime(LocalDateTime.now());

        // 3. Lấy Zone
        Zone zone = parkingTicket.getZone();

        // 4. Giảm số lượng xe trong bãi
        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);

        // 5. Lưu Zone
        zoneRepository.save(zone);

        // 6. Lưu Ticket
        ParkingTicket savedTicket =
                parkingTicketRepository.save(parkingTicket);

        // 7. Trả DTO
        return TicketResponse.builder()
                .id(savedTicket.getId())
                .licensePlate(savedTicket.getVehicle().getLicensePlate())
                .zoneName(savedTicket.getZone().getName())
                .checkInTime(savedTicket.getCheckInTime())
                .checkOutTime(savedTicket.getCheckOutTime())
                .build();
    }

    @Override
    public List<TicketSummaryResponse> getTodayTicketSummary() {

        return parkingTicketRepository.getTodayTicketSummary();

    }

}