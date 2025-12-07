package org.example.rideshare.controller;

import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.RideRequest;
import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping("/rides")
    public ResponseEntity<Ride> createRide(
            @RequestBody RideRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(rideService.createRide(request, userDetails));
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> getMyRides(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(rideService.getMyRides(userDetails));
    }

    @GetMapping("/driver/rides/requests")
    public ResponseEntity<List<Ride>> getRideRequests() {
        return ResponseEntity.ok(rideService.getAvailableRides());
    }

    @PostMapping("/driver/rides/{id}/accept")
    public ResponseEntity<Ride> acceptRide(
            @PathVariable String id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(rideService.acceptRide(id, userDetails));
    }

    @PostMapping("/rides/{id}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String id) {
        return ResponseEntity.ok(rideService.completeRide(id));
    }
}
