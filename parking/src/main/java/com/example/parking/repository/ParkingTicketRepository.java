package com.example.parking.repository;

import com.example.parking.dto.response.TicketSummaryResponse;
import com.example.parking.models.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingTicketRepository
        extends JpaRepository<ParkingTicket,Long> {

    Optional<ParkingTicket>
    findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(
            Long vehicleId
    );

    @Query("""
        SELECT new com.example.parking.dto.response.TicketSummaryResponse(
                pt.id,
                v.licensePlate,
                z.name,
                pt.checkInTime,
                pt.checkOutTime
        )
        FROM ParkingTicket pt
        JOIN pt.vehicle v
        JOIN pt.zone z
        WHERE pt.checkInTime >= CURRENT_DATE
        ORDER BY pt.checkInTime DESC
        """)
    List<TicketSummaryResponse> getTodayTicketSummary();

}
