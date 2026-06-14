package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.exception.OrderItemNotFoundException;
import ua.opnu.labwork4.model.OrderItem;
import ua.opnu.labwork4.repository.OrderItemRepository;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository repo;

    public OrderItemService(OrderItemRepository repo) {
        this.repo = repo;
    }

    public List<OrderItem> getAll() {
        return repo.findAll();
    }

    public OrderItem getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new OrderItemNotFoundException(id));
    }

    public OrderItem create(OrderItem item) {
        return repo.save(item);
    }


    public void delete(Long id) {
        repo.deleteById(id);
    }
}