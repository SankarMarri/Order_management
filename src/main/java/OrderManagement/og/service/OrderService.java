package OrderManagement.og.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import OrderManagement.og.entity.Order;
import OrderManagement.og.kafka.OrderProducer;
import OrderManagement.og.repository.OrderRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderProducer orderProducer;


    public Order saveOrder(Order order) {
        Order savedOrder = orderRepository.save(order);

        orderProducer.sendMessage(savedOrder);

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    



}
