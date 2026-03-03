package com.jumbotail.shipping.service;

import com.jumbotail.shipping.entity.*;
import com.jumbotail.shipping.repository.*;
import com.jumbotail.shipping.util.DistanceUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
@RequiredArgsConstructor
public class ShippingService {

    private final SellerRepository sellerRepository;
    private final CustomerRepository customerRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;

    // 1️⃣ Find nearest warehouse to seller
    public Warehouse findNearestWarehouse(Long sellerId) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        return warehouseRepository.findAll().stream()
                .min(Comparator.comparing(w ->
                        DistanceUtil.calculate(
                                seller.getLocation().getLat(),
                                seller.getLocation().getLng(),
                                w.getLocation().getLat(),
                                w.getLocation().getLng()
                        )))
                .orElseThrow(() -> new RuntimeException("No warehouse found"));
    }

    // 2️⃣ Calculate shipping charge
    public double calculateShipping(Long sellerId,
                                    Long customerId,
                                    String deliverySpeed) {

        Warehouse warehouse = findNearestWarehouse(sellerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Product product = productRepository.findAll().stream()
                .filter(p -> p.getSeller().getId().equals(sellerId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));

        double distance = DistanceUtil.calculate(
                warehouse.getLocation().getLat(),
                warehouse.getLocation().getLng(),
                customer.getLocation().getLat(),
                customer.getLocation().getLng()
        );

        double weight = product.getWeight();
        double baseCharge;

        // 🚛 Transport slab logic
        if (distance <= 100) {
            baseCharge = distance * weight * 3; // MiniVan
        } else if (distance <= 500) {
            baseCharge = distance * weight * 2; // Truck
        } else {
            baseCharge = distance * weight * 1; // Aeroplane
        }

        double finalCharge = baseCharge + 10; // Standard base charge

        // ⚡ Express logic
        if ("express".equalsIgnoreCase(deliverySpeed)) {
            finalCharge += 1.2 * weight;
        }

        return Math.round(finalCharge * 100.0) / 100.0;
    }
}