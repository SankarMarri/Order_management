package OrderManagement.og.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import OrderManagement.og.entity.Order;
//import OrderManagement.og.kafka.OrderProducer;
import OrderManagement.og.service.OrderService;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    //@Autowired
    //private OrderProducer orderProducer;

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        orderService.saveOrder(order);
        //String message= "Order created for: " + order.getProductName() + ",Qty:" + order.getQuantity() + ",Price: "+order.getPrice();
        //orderProducer.sendMessage(order);
        return "Order sent to Kafka: " + order.getProductName();
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}

