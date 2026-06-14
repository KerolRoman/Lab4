package ua.opnu.labwork4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrderDTO {

    @NotBlank(message = "Status cannot be empty")
    private String status;

    @NotNull(message = "Total amount is required")
    @Positive(message = "Total amount must be positive")
    private Double totalAmount;

    public String getStatus() {
        return status;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
}