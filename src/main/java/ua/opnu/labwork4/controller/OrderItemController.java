package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.OrderItemDTO;
import ua.opnu.labwork4.model.OrderItem;
import ua.opnu.labwork4.repository.OrderItemRepository;
import ua.opnu.labwork4.service.OrderItemService;

import java.util.List;

@RestController
@RequestMapping("/order-items")
public class OrderItemController {

    private final OrderItemService service;
    private final OrderItemRepository repo;

    public OrderItemController(OrderItemService service, OrderItemRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @PostMapping
    public OrderItem create(@Valid @RequestBody OrderItemDTO dto) {

        OrderItem item = new OrderItem();

        item.setQuantity(dto.getQuantity());
        item.setPrice(dto.getPrice());

        return service.create(item);
    }

    @GetMapping
    public ResponseEntity<List<OrderItem>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItem>> getByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(repo.findByOrderId(orderId));
    }
}