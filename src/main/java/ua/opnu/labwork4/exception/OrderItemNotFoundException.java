package ua.opnu.labwork4.exception;

public class OrderItemNotFoundException extends RuntimeException {

    public OrderItemNotFoundException(Long id) {
        super("OrderItem with id " + id + " not found");
    }
}