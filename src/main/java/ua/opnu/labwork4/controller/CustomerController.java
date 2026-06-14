package ua.opnu.labwork4.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.CustomerDTO;
import ua.opnu.labwork4.model.Customer;
import ua.opnu.labwork4.model.Order;
import ua.opnu.labwork4.repository.OrderRepository;
import ua.opnu.labwork4.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Tag(
        name = "Управління клієнтами",
        description = "Робота з клієнтами інтернет-магазину"
)
public class CustomerController {

    private final CustomerService service;
    private final OrderRepository orderRepo;

    public CustomerController(CustomerService service, OrderRepository orderRepo) {
        this.service = service;
        this.orderRepo = orderRepo;
    }

    @Operation(
            summary = "Створити клієнта",
            description = "Створює нового клієнта після проходження валідації"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клієнта створено"),
            @ApiResponse(responseCode = "400", description = "Некоректні дані")
    })
    @PostMapping
    public Customer create(@Valid @RequestBody CustomerDTO dto) {

        Customer customer = new Customer();

        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());

        return service.create(customer);
    }

    @Operation(
            summary = "Отримати всіх клієнтів",
            description = "Повертає список усіх зареєстрованих клієнтів"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список клієнтів отримано")
    })
    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @Operation(
            summary = "Отримати клієнта за ID",
            description = "Повертає клієнта якщо він існує в базі даних"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клієнта знайдено"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(
            summary = "Видалити клієнта",
            description = "Видаляє клієнта за вказаним ідентифікатором"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клієнта видалено"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }

    @Operation(
            summary = "Отримати замовлення клієнта",
            description = "Повертає всі замовлення конкретного клієнта"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Замовлення клієнта отримані"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @GetMapping("/{id}/orders")
    public ResponseEntity<List<Order>> getOrders(@PathVariable Long id) {
        return ResponseEntity.ok(orderRepo.findByCustomerId(id));
    }
}