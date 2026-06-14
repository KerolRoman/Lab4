package ua.opnu.labwork4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/products/count")
    public ResponseEntity<String> productsCount() {
        return ResponseEntity.ok("Products count OK");
    }

    @GetMapping("/customers/count")
    public ResponseEntity<String> customersCount() {
        return ResponseEntity.ok("Customers count OK");
    }

    @GetMapping("/orders/active")
    public ResponseEntity<String> activeOrders() {
        return ResponseEntity.ok("Active orders OK");
    }

    @GetMapping("/orders/completed")
    public ResponseEntity<String> completedOrders() {
        return ResponseEntity.ok("Completed orders OK");
    }

    @GetMapping("/products/by-category")
    public ResponseEntity<String> byCategory() {
        return ResponseEntity.ok("Products by category OK");
    }
}