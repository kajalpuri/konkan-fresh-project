package konkan_backend.controller;

import konkan_backend.model.Order;
import konkan_backend.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // Save Order
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        return orderRepository.save(order);
    }

    // Get All Orders
    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }
}