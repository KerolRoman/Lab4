package ua.opnu.labwork4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/products")
    public String searchProducts(@RequestParam String query) {
        return "Search products: " + query;
    }

    @GetMapping("/customers")
    public String searchCustomers(@RequestParam String query) {
        return "Search customers: " + query;
    }

    @GetMapping("/orders")
    public String searchOrders(@RequestParam String query) {
        return "Search orders: " + query;
    }
}