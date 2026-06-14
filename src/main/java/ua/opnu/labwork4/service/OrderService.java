package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.exception.OrderNotFoundException;
import ua.opnu.labwork4.model.Order;
import ua.opnu.labwork4.repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public List<Order> getAll() {
        return repo.findAll();
    }

    public Order getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order create(Order order) {
        return repo.save(order);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}