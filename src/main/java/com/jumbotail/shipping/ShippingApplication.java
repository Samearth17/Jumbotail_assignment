package com.jumbotail.shipping;

import com.jumbotail.shipping.entity.*;
import com.jumbotail.shipping.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ShippingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShippingApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(SellerRepository sellerRepo,
                               CustomerRepository customerRepo,
                               WarehouseRepository warehouseRepo,
                               ProductRepository productRepo) {
        return args -> {

            // 🔹 Create Seller
            Location sellerLoc = new Location();
            sellerLoc.setLat(12.97);
            sellerLoc.setLng(77.59);

            Seller seller = new Seller();
            seller.setName("Nestle Seller");
            seller.setLocation(sellerLoc);
            sellerRepo.save(seller);

            // 🔹 Create Product
            Product product = new Product();
            product.setName("Maggie");
            product.setWeight(0.5);
            product.setPrice(10);
            product.setSeller(seller);
            productRepo.save(product);

            // 🔹 Create Customer
            Location customerLoc = new Location();
            customerLoc.setLat(13.08);
            customerLoc.setLng(77.60);

            Customer customer = new Customer();
            customer.setName("Shree Kirana");
            customer.setPhone("9847000000");
            customer.setLocation(customerLoc);
            customerRepo.save(customer);

            // 🔹 Create Warehouse
            Location warehouseLoc = new Location();
            warehouseLoc.setLat(12.99);
            warehouseLoc.setLng(77.61);

            Warehouse warehouse = new Warehouse();
            warehouse.setName("BLR Warehouse");
            warehouse.setLocation(warehouseLoc);
            warehouseRepo.save(warehouse);
        };
    }
}