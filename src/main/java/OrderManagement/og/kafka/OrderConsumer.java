package OrderManagement.og.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import OrderManagement.og.entity.Order;



@Service
public class OrderConsumer {

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consume(Order order) {
    System.out.println("Received Order: " 
        + order.getProductName()
        + ", Qty: " + order.getQuantity()
        + ", Price: " + order.getPrice());
}
}