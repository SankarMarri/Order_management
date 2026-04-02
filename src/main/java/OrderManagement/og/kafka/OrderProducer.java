package OrderManagement.og.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import OrderManagement.og.entity.Order;

@Service
public class OrderProducer {

    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;

    private static final String TOPIC ="order-topic";

    public void sendMessage(Order order) {
        kafkaTemplate.send(TOPIC, order);
    }
}
