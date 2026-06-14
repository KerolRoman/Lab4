package ua.opnu.labwork4.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.ProductDTO;
import ua.opnu.labwork4.model.Product;
import ua.opnu.labwork4.repository.ProductRepository;
import ua.opnu.labwork4.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(
        name = "Управління товарами",
        description = "Операції створення, перегляду, пошуку та видалення товарів"
)
public class ProductController {

    private final ProductService service;
    private final ProductRepository repo;

    public ProductController(ProductService service, ProductRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @Operation(
            summary = "Отримати всі товари",
            description = "Повертає список усіх товарів магазину"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список товарів успішно отримано"),
            @ApiResponse(responseCode = "500", description = "Внутрішня помилка сервера")
    })
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @Operation(
            summary = "Отримати товар за ID",
            description = "Повертає товар якщо він існує в базі даних"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар знайдено"),
            @ApiResponse(responseCode = "404", description = "Товар не знайдено")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(
            summary = "Створити товар",
            description = "Створює новий товар після перевірки DTO та валідації"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації")
    })
    @PostMapping
    public Product create(@Valid @RequestBody ProductDTO dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        return service.create(product);
    }

    @Operation(
            summary = "Видалити товар",
            description = "Видаляє товар за вказаним ідентифікатором"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Товар не знайдено")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }

    @Operation(
            summary = "Отримати товари категорії",
            description = "Повертає всі товари що належать до вибраної категорії"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список товарів отримано"),
            @ApiResponse(responseCode = "404", description = "Категорію не знайдено")
    })
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(repo.findByCategoriesId(categoryId));
    }
}