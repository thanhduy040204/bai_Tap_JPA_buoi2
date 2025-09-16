package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Order;
import comcybersoft.demojpa10.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderRepository orderRepository;
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }
    @GetMapping("/search")
    public List<Order> searchOrders(
            @RequestParam("start") String start,
            @RequestParam("end") String end
    ) {
        LocalDateTime startDate = LocalDateTime.parse(start);
        LocalDateTime endDate = LocalDateTime.parse(end);
        return orderRepository.findByCreatedAtBetween(startDate, endDate);
    }
    @GetMapping("/top")
    public List<Order> getTopOrders() {
        return orderRepository.findTop5ByOrderByTotalAmountDesc();
    }
}
