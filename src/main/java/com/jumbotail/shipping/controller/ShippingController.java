package com.jumbotail.shipping.controller;

import com.jumbotail.shipping.entity.Warehouse;
import com.jumbotail.shipping.service.ShippingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ShippingController {

    private final ShippingService shippingService;

    // 1️⃣ GET nearest warehouse
    @GetMapping("/warehouse/nearest")
    public Warehouse getNearestWarehouse(@RequestParam Long sellerId) {
        return shippingService.findNearestWarehouse(sellerId);
    }

    // 2️⃣ POST calculate shipping charge
    @PostMapping("/shipping-charge/calculate")
    public Map<String, Object> calculateShipping(@RequestBody Map<String, Object> request) {

        Long sellerId = Long.valueOf(request.get("sellerId").toString());
        Long customerId = Long.valueOf(request.get("customerId").toString());
        String deliverySpeed = request.get("deliverySpeed").toString();

        double charge = shippingService.calculateShipping(
                sellerId,
                customerId,
                deliverySpeed
        );

        return Map.of("shippingCharge", charge);
    }
}