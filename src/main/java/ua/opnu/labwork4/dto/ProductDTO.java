package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "DTO для створення товару")
public class ProductDTO {

    @Schema(description = "Ідентифікатор товару", example = "1")
    private Long id;

    @Schema(
            description = "Назва товару",
            example = "Gaming Mouse",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Schema(
            description = "Опис товару",
            example = "RGB gaming mouse",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Description cannot be empty")
    private String description;

    @Schema(
            description = "Ціна товару",
            example = "1499.99",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Price is required")
    @Min(value = 1, message = "Price must be greater than 0")
    private Double price;

    @Schema(
            description = "Кількість на складі",
            example = "25",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock;

    public ProductDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}